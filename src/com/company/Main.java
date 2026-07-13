package com.company;

import java.lang.reflect.*;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public Object factory(Class<?> clazz, Object[] arg) {
        Constructor<?>[] declaredConstructors = clazz.getDeclaredConstructors();
        Constructor<?> declaredConstructor = null;
        List<Object> list = new ArrayList<>(Arrays.asList(arg));
        try {
            if (declaredConstructors.length == 1) {
                declaredConstructor = declaredConstructors[0];
            } else {
                for (Constructor<?> constructor : declaredConstructors) {
                    if (constructor.isAnnotationPresent(com.company.Constructor.class)) {
                        declaredConstructor = constructor;
                    }
                }
            }
            Parameter[] parameters = declaredConstructor.getParameters();
            if (parameters.length != 0) {
                for (Parameter parameter : parameters) {
                    if (parameter.isAnnotationPresent(Value.class)) {
                        String value = parameter.getDeclaredAnnotation(Value.class).value();
                        list.add(value);
                    }
                }
            }
            Object o = declaredConstructor.newInstance(list.toArray());
            Field[] declaredFields = clazz.getDeclaredFields();
            for (Field declaredField : declaredFields) {
                if (declaredField.isAnnotationPresent(Value.class)) {
                    String value = declaredField.getDeclaredAnnotation(Value.class).value();
                    declaredField.setAccessible(true);
                    Class<?> type = declaredField.getType();
                    if (type.equals(int.class)) {
                        int i = Integer.parseInt(value);
                        declaredField.set(o, i);
                    } else {
                        declaredField.set(o, value);
                    }
                }
            }
            Method[] declaredMethods = clazz.getDeclaredMethods();
            for (Method declaredMethod : declaredMethods) {
                if (declaredMethod.isAnnotationPresent(Init.class)) {
                    declaredMethod.invoke(o);
                }
            }
            return o;
        } catch (InstantiationException | InvocationTargetException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return null;
    }

    public double inv(double a, double b, Calculator calculator, String operation) {
        Class<Calculator> calculatorClass = Calculator.class;
        Method[] declaredMethods = calculatorClass.getDeclaredMethods();
        for (Method declaredMethod : declaredMethods) {
            switch (operation) {
                case "sum":
                    if (declaredMethod.isAnnotationPresent(SUM.class)) {
                        try {
                            return (double) declaredMethod.invoke(calculator, a, b);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case "sub":
                    if (declaredMethod.isAnnotationPresent(SUB.class)) {
                        Object invoke = null;
                        try {
                            invoke = declaredMethod.invoke(calculator, a, b);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                        return (double) invoke;
                    }
                    break;
                case "mul":
                    if (declaredMethod.isAnnotationPresent(MUL.class)) {
                        try {
                            return (double) declaredMethod.invoke(calculator, a, b);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case "div":
                    if (declaredMethod.isAnnotationPresent(DIV.class)) {
                        try {
                            return (double) declaredMethod.invoke(calculator, a, b);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
            }
        }
        return 0;
    }

    public static void main(String[] args) throws IllegalAccessException, InvocationTargetException, InstantiationException {
        Main main = new Main();
        Object factory = main.factory(User.class, new Object[]{});
        System.out.println(factory);
//        Class<User> userClass = User.class;
//        userClass.getDeclaredConstructors()[0].newInstance()


//        User user = new User(22, "Test");
//

//        int id = 1;
//        List<Object> objects = new ArrayList<>();
//        objects.add(id);
//        Class<User> userClass = User.class;
//        Constructor<?> declaredConstructor = userClass.getDeclaredConstructors()[0];
//        Parameter[] parameters = declaredConstructor.getParameters();
//        for (Parameter parameter : parameters) {
//            if (parameter.isAnnotationPresent(Value.class)) {
////                String value = parameter.getDeclaredAnnotation(Value.class).value();
//                objects.add(null);
//                declaredConstructor.newInstance(objects.toArray());
//            }
//        }


//        Method[] declaredMethods = userClass.getDeclaredMethods();
//        for (Method declaredMethod : declaredMethods) {
//            if (declaredMethod.isAnnotationPresent(SUM.class)) {
//                Object invoke = declaredMethod.invoke(user, 2, 2);
//                System.out.println("Result " + invoke);
//            }
//        }


//        Field[] declaredFields = userClass.getDeclaredFields();
//        Field declaredField = declaredFields[0];
//        declaredField.setAccessible(true);
//        declaredField.set(user, 90);
//        System.out.println(user);


//        Method[] declaredMethods = userClass.getDeclaredMethods();
//        Method declaredMethod = declaredMethods[0];
//        Object invoke = declaredMethod.invoke(user);
//        System.out.println(invoke);

//        Constructor<?>[] declaredConstructors = userClass.getDeclaredConstructors();
//        Constructor<?> declaredConstructor = declaredConstructors[0];
//        Object test = declaredConstructor.newInstance(1, "Test");
//        System.out.println(test);
    }
}
