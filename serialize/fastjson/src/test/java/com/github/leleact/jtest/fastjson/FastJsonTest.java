package com.github.leleact.jtest.fastjson;


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;

@Slf4j
public class FastJsonTest {

    @Test
    public void NullObjectTest() {
        String str = JSON.toJSONString(null);
        log.info("null object to JSONString is [{}]", str);
        Assertions.assertEquals("null", str);
    }

    @Test
    public void pojoTest() {
        Order order = new Order();
        order.setField1("1");
        order.setField2("2");
        order.setField3("3");

        String str = JSON.toJSONString(order);

        log.debug(str);
    }


    @Test
    public void listTest() {
        Group group = new Group();

        User user1 = new User();
        user1.setId("U1");
        user1.setName("UN1");

        User user2 = new User();
        user2.setId("U2");
        user2.setName("UN2");

        group.setUserList(new LinkedList<>());

        group.getUserList().add(user1);
        group.getUserList().add(user2);

        group.setId("G1");
        group.setGroupName("GN1");

        String str = JSON.toJSONString(group);

        log.debug(str);
    }

    @Test
    public void muiltyObjTest() {
        MuiltiObject mob = new MuiltiObject();

        mob.setId("M1");
        mob.setName("NAME1");

        Group group = new Group();

        User user1 = new User();
        user1.setId("U1");
        user1.setName("UN1");

        User user2 = new User();
        user2.setId("U2");
        user2.setName("UN2");

        group.setUserList(new LinkedList<>());

        group.getUserList().add(user1);
        group.getUserList().add(user2);

        group.setId("G1");
        group.setGroupName("GN1");

        mob.setGroup(group);

        Order order = new Order();
        order.setField1("1");
        order.setField2("2");
        order.setField3("3");

        mob.setOrder(order);

        String str = JSON.toJSONString(mob);
        log.debug(str);
    }

    @Test
    public void parseIntoInnerClass() {
        String str = "{\"filed1\":\"aa\", \"filed2\":\"bb\"}";

        HasStaticInnerClass.InnerClass innerClass = JSONObject.parseObject(str, HasStaticInnerClass.InnerClass.class);

        Assertions.assertEquals("aa", innerClass.getFiled1());
        Assertions.assertEquals("bb", innerClass.getFiled2());
    }

    @Test
    public void instanceInnerClass() {

        HasInnerClass hic = new HasInnerClass();

        HasInnerClass.InnerClass ic = hic.new InnerClass();

        ic.setFiled1("aa");
        ic.setFiled2("bb");

        log.debug(JSONObject.toJSONString(ic));
    }

    @Test
    public void orderField() {

        Order order = new Order();
        order.setField1("11");
        order.setField2("22");
        order.setField3("33");
        order.setAb("ab");
        order.setBb("bb");
        order.setA("a");
        log.debug(JSONObject.toJSONString(order));
    }

    @Test
    public void personTest() {
        // fastjson2 strict mode requires quoted field names; enable lenient parsing
        String str = "{name:\"咳咳\"}";
        Person person = JSON.parseObject(str, Person.class, JSONReader.Feature.AllowUnQuotedFieldNames);
        log.debug("" + person.getAge());
    }

    @Test
    public void beanHasJSONObj() {

        PersonHasJsonObj p = new PersonHasJsonObj();

        p.setName("333");
        p.setAge(12);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("aa", "11");
        jsonObject.put("bb", "22");
        p.setJsonObject(jsonObject);

        log.debug(JSONObject.toJSONString(p));
    }

    @Test
    public void parseComplexObject() {

        B b = new B();
        b.setbName("bname");

        A a = new A();
        a.setaName("aname");

        b.setA(a);

        String str = JSONObject.toJSONString(b);
        log.info(str);

        B b1 = JSONObject.parseObject(str, B.class);

        log.info(b1.getbName() + ", " + b1.getA().getaName());
    }

    @Test
    public void listsTest() {

        ListBean b = new ListBean();

        b.setId("1");
        b.setLists(new ArrayList<>());
        b.getLists().add("a");
        b.getLists().add("a");
        b.getLists().add("b");

        log.info(JSONObject.toJSONString(b));
    }

    @Test
    public void deSerializeTest() {
        String str = "{}";
        PrimitiveTypePojo pojo = JSON.parseObject(str, PrimitiveTypePojo.class);
        log.info("pojo = [{}]", pojo);
        Assertions.assertEquals(0, pojo.getI());
    }
}
