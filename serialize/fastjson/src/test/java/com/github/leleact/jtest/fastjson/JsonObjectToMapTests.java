package com.github.leleact.jtest.fastjson;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class JsonObjectToMapTests {

    @Test
    public void objectToMap() {

        List<String> list = new ArrayList<>();

        list.add("11");
        list.add("22");

        Object obj = JSON.toJSON(list);  // JSONArray

        Assertions.assertTrue( (obj instanceof JSONArray) );

    }

}
