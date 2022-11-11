package com.thunder.bluff.utils;

/**
 * <b><code>OrderIdGeneratorUtil</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/19 10:19 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
public class IdGeneratorUtils {
    /**
     *  Id起始时间， 北京时间 2020-04-01 00:00:00
     */
    private static final long EPOCH = 1585670400000L;

    /**
     * ContractId扩容分叉时间，北京时间 2020-09-20 00:00:00
     */
    private static final long SPILT_TIME = 1600531200000L;

    private static final long TIMESTAMP_SHIFT = 22;

    private static final IdGenerator DEFAULT_OLD_ID_GENERATOR = new IdGenerator(0, 7, 5, 10);
    private static final IdGenerator DEFAULT_NEW_ID_GENERATOR = new IdGenerator(0, 9, 4, 9);

    private IdGenerator oldIdGenerator;
    private IdGenerator newIdGenerator;

    public IdGeneratorUtils(long workerId) {
        oldIdGenerator = new IdGenerator(workerId, 7, 5, 10);
        newIdGenerator = new IdGenerator(workerId, 9, 4, 9);
    }

    public synchronized long nextId(int contractId) {
        if (isUseNewIdGenerator(System.currentTimeMillis())) {
            return newIdGenerator.nextId(contractId);
        } else {
            return oldIdGenerator.nextId(contractId);
        }
    }

    private static boolean isUseNewIdGenerator(long timestamp) {
        return timestamp >= SPILT_TIME;
    }

    public static long getTimestamp(long id) {
        return (id >> TIMESTAMP_SHIFT) + EPOCH;
    }

    public static int getContractId(long id) {
        long timestamp = getTimestamp(id);
        if (isUseNewIdGenerator(timestamp)) {
            return DEFAULT_NEW_ID_GENERATOR.getContractId(id);
        } else {
            return DEFAULT_OLD_ID_GENERATOR.getContractId(id);
        }
    }

    public static int getWorkerId(long id) {
        long timestamp = getTimestamp(id);
        if (isUseNewIdGenerator(timestamp)) {
            return DEFAULT_NEW_ID_GENERATOR.getWorkerId(id);
        } else {
            return DEFAULT_OLD_ID_GENERATOR.getWorkerId(id);
        }
    }

    public static long getId(long timestamp) {
        return (timestamp - EPOCH) << TIMESTAMP_SHIFT;
    }

    public static class IdGenerator {
        private long contractIdBits;
        private long workerIdBits;

        private long workerIdShift;
        private long contractIdShift;
        private long timestampShift;

        private long sequenceMask;
        private long maxContractId;

        private long workerId;
        private long sequence;
        private long lastTimestamp = -1L;

        IdGenerator(long workerId, long contractIdBits, long workerIdBits, long sequenceBits) {
            long maxWorkerId = ~(-1L << workerIdBits);
            if (workerId > maxWorkerId || workerId < 0) {
                throw new IllegalArgumentException("Worker Id can't be greater than " + maxWorkerId + " or less than 0");
            }

            this.contractIdBits = contractIdBits;
            this.workerIdBits = workerIdBits;

            this.workerId = workerId;
            this.workerIdShift = sequenceBits;
            this.contractIdShift = sequenceBits + workerIdBits;
            this.timestampShift = sequenceBits + workerIdBits + contractIdBits;
            this.sequenceMask = ~(-1L << sequenceBits);
            this.maxContractId = ~(-1L << contractIdBits);
        }

        synchronized long nextId(int contractId) {
            if (contractId > maxContractId) {
                throw new RuntimeException("Exceed max contract id " + maxContractId);
            }

            long timestamp = timeGen();
            if (timestamp < lastTimestamp) {
                throw new RuntimeException(
                    String.format("Clock moved backwards. Refusing to generate id for %d milliseconds",
                        lastTimestamp - timestamp));
            }

            if (lastTimestamp == timestamp) {
                sequence = (sequence + 1) & sequenceMask;
                if (sequence == 0) {
                    timestamp = tilNextMillis(lastTimestamp);
                }
            } else {
                sequence = 0;
            }
            lastTimestamp = timestamp;

            return ((timestamp - EPOCH) << timestampShift) |
                (contractId << contractIdShift) |
                (workerId << workerIdShift) | sequence;
        }

        public int getContractId(long id) {
            return (int) ((id >> contractIdShift) & ~(-1 << contractIdBits));
        }

        public int getWorkerId(long id) {
            return (int) ((id >> workerIdShift) & ~(-1 << workerIdBits));
        }

        private long tilNextMillis(long lastTimestamp) {
            long timestamp = timeGen();
            while (timestamp <= lastTimestamp) {
                timestamp = timeGen();
            }
            return timestamp;
        }

        private long timeGen() {
            return System.currentTimeMillis();
        }
    }

}
