
package com.example.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        CreateUserTest.class,
        GetUsersTest.class
})
public class ApiTestSuite {
}