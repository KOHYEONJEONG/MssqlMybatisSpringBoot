package com.example.demo.interceptor;

import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;

import java.util.Properties;

@Intercepts({
        @Signature(type = Executor.class, method = "query",
                args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class}),
        @Signature(type = Executor.class, method = "update",
                args = {MappedStatement.class, Object.class})
})
public class TableTraceInterceptor implements Interceptor {
    @Override
    public Object intercept(Invocation inv) throws Throwable {

        MappedStatement ms = (MappedStatement) inv.getArgs()[0];
        Object param  = inv.getArgs().length > 1 ? inv.getArgs()[1]:null;

        BoundSql boundSql = ms.getBoundSql(param);
        String sql = boundSql.getSql().toLowerCase();

        String lowerSql = sql.toLowerCase();
        // MemberMaster만 추척 ( 스키마 표기 / 백틱 / 괄호를 대비해 느슨하게)
        if(lowerSql.contains("membermaster")) {
            // Mapper id
            System.out.println("[TRACE-A] mapperId="+ms.getId());
            System.out.println("[TRACE-MM] sql = " + boundSql.getSql());

            // ✅ 호출 스택 중에서 우리 패키지(com.example.demo)만 필터링
            StackTraceElement[] st = Thread.currentThread().getStackTrace();
            for (StackTraceElement e : st) {
                String className = e.getClassName();
                if (className.startsWith("com.example.demo")
                        && !className.contains("interceptor")) { // 자기 자신 제외
                    System.out.println("  ▶ " + className + "." + e.getMethodName()
                            + " (line " + e.getLineNumber() + ")");
                }
            }
            System.out.println("────────────────────────────────────────────");

        }

//
//        [TRACE-A] mapperId=com.example.demo.mapper.MemberMasterMapper.select   (해석 :  🔸<select id="select"> )
        //        at java.base/java.lang.Thread.getStackTrace(Thread.java:1610)
        //        at com.example.demo.interceptor.TableTraceInterceptor.intercept(TableTraceInterceptor.java:36)
        //        at org.apache.ibatis.plugin.Plugin.invoke(Plugin.java:59)
        //        at jdk.proxy2/jdk.proxy2.$Proxy76.query(Unknown Source)
        //        at org.apache.ibatis.session.defaults.DefaultSqlSession.selectList(DefaultSqlSession.java:154)
        //        at org.apache.ibatis.session.defaults.DefaultSqlSession.selectList(DefaultSqlSession.java:147)
        //        at org.apache.ibatis.session.defaults.DefaultSqlSession.selectList(DefaultSqlSession.java:142)
        //        at org.apache.ibatis.session.defaults.DefaultSqlSession.selectOne(DefaultSqlSession.java:75)
        //        at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
        //        at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:77)
        //[TRACE-A] sql= SELECT TOP 10 *
//                FROM MemberMaster
        //        WHERE id = ?
        //        ORDER BY regDate DESC

        return inv.proceed();
    }

    public Object plugin(Object target) { return Plugin.wrap(target, this); }
    public void setProperties(Properties properties) {}




}
