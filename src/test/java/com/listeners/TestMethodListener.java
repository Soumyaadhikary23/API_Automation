package com.rebelfoods.eatsure.listeners;

import org.slf4j.MDC;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

public class TestMethodListener implements IInvokedMethodListener {

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            String testMethodName = method.getTestMethod().getMethodName();
            String testClassName = method.getTestMethod().getTestClass().getName();
            String shortClassName = testClassName.substring(testClassName.lastIndexOf('.') + 1);
            
            MDC.put("testMethod", shortClassName + "." + testMethodName);
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            MDC.remove("testMethod");
        }
    }
}
