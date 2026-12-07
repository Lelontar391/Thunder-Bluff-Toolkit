package com.thunder.bluff;

import com.fasterxml.jackson.core.type.TypeReference;
import com.thunder.bluff.ret.R;
import com.thunder.bluff.ret.ResultCode;
import com.thunder.bluff.utils.JsonUtils;
import com.thunder.bluff.utils.ObjUtils;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author xuzhennan
 * @since 2026-12-07
 */
class CompatibilityTest {

    @Test
    void responseCodesAndSuccessFlagsRemainStable() {
        assertEquals(200, ResultCode.SUCCESS.getCode());
        assertEquals(400, ResultCode.FAILURE.getCode());
        assertEquals(401, ResultCode.UN_AUTHORIZED.getCode());
        assertEquals(404, ResultCode.NOT_FOUND.getCode());
        assertEquals(500, ResultCode.INTERNAL_SERVER_ERROR.getCode());

        R<String> success = R.data("value");
        assertEquals(200, success.getCode());
        assertTrue(success.isSuccess());
        assertTrue(R.isSuccess(success));
        assertFalse(R.isSuccess(null));

        R<String> failure = R.fail("failed");
        assertEquals(400, failure.getCode());
        assertFalse(failure.isSuccess());
        assertTrue(R.isNotSuccess(failure));
    }

    @Test
    void jsonRoundTripsAndKeepsSnakeCaseBehavior() {
        Person person = new Person();
        person.setFirstName("Ada");
        assertEquals("{\"firstName\":\"Ada\"}", JsonUtils.toJson(person));
        assertEquals("{\"first_name\":\"Ada\"}", JsonUtils.toJsonSnake(person));

        Person restored = JsonUtils.toObj("{\"firstName\":\"Ada\",\"unknown\":1}", Person.class);
        assertNotNull(restored);
        assertEquals("Ada", restored.getFirstName());
        assertEquals("Ada", JsonUtils.toObjSnake("{\"first_name\":\"Ada\"}", Person.class).getFirstName());
        List<Person> list = JsonUtils.toObj("[{\"firstName\":\"Ada\"}]", new TypeReference<List<Person>>() {});
        assertEquals("Ada", list.get(0).getFirstName());
        assertNull(JsonUtils.toObj("", Person.class));
    }

    @Test
    void beanMappingCopiesPropertiesIntoClassAndExistingInstance() {
        Person source = new Person();
        source.setFirstName("Ada");
        Person mapped = ObjUtils.map(source, Person.class);
        assertEquals("Ada", mapped.getFirstName());

        Person destination = new Person();
        ObjUtils.map(source, destination);
        assertEquals("Ada", destination.getFirstName());
        assertNotNull(ObjUtils.getMapper());
    }

    /**
     * @author xuzhennan
     * @since 2026-12-07
     */
    public static class Person {
        private String firstName;

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
    }
}
