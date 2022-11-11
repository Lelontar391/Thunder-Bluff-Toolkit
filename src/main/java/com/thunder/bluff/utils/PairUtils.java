package com.thunder.bluff.utils;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * <b><code>Pair</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/14 7:37 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
@Getter
@ToString
@EqualsAndHashCode
public class PairUtils<L, R> {
    private static final PairUtils<Object, Object> EMPTY = new PairUtils<>(null, null);

    private final L left;
    private final R right;

    /**
     * Returns an empty pair.
     */
    @SuppressWarnings("unchecked")
    public static <L, R> PairUtils<L, R> empty() {
        return (PairUtils<L, R>) EMPTY;
    }

    /**
     * Constructs a pair with its left value being {@code left}, or returns an empty pair if
     * {@code left} is null.
     *
     * @return the constructed pair or an empty pair if {@code left} is null.
     */
    public static <L, R> PairUtils<L, R> createLeft(L left) {
        if (left == null) {
            return empty();
        } else {
            return new PairUtils<>(left, null);
        }
    }

    /**
     * Constructs a pair with its right value being {@code right}, or returns an empty pair if
     * {@code right} is null.
     *
     * @return the constructed pair or an empty pair if {@code right} is null.
     */
    public static <L, R> PairUtils<L, R> createRight(R right) {
        if (right == null) {
            return empty();
        } else {
            return new PairUtils<>(null, right);
        }
    }

    public static <L, R> PairUtils<L, R> create(L left, R right) {
        if (right == null && left == null) {
            return empty();
        } else {
            return new PairUtils<>(left, right);
        }
    }

    private PairUtils(L left, R right) {
        this.left = left;
        this.right = right;
    }

}