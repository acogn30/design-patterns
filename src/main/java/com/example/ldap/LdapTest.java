package com.example.ldap;

import java.io.Console;
import java.util.Hashtable;

import javax.naming.AuthenticationException;
import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class LdapTest {
    public static void main(String[] args) {

        Console console = System.console();

        if (console == null) {
            System.out.println("run in CMD");
            return;
        }

        String userName = console.readLine("UserName: ");
        String password = new String(console.readPassword("Password: "));

        if (userName.isBlank() || password.isEmpty()) {
            System.out.println("UserName or Password is emtpy");
            return;
        }

        Hashtable<String, String> env = new Hashtable<>();

        env.put(Context.INITIAL_CONTEXT_FACTORY,
                "com.sun.jndi.ldap.LdapCtxFactory");

        env.put(Context.PROVIDER_URL,
                "ldap://localhost:10389");

        env.put(Context.SECURITY_AUTHENTICATION, "simple");

        env.put(Context.SECURITY_PRINCIPAL,
                "cn=" + userName + ",ou=IT,dc=obuat,dc=corp");

        env.put(Context.SECURITY_CREDENTIALS, password);

        try {
            DirContext ctx = new InitialDirContext(env);
            System.out.println("Bind Success");
            ctx.close();

        } catch (AuthenticationException e) {
            System.out.println("Authentication Failed");
            System.out.println(e.getMessage());

        } catch (NamingException e) {
            System.out.println("LDAP Error");
            System.out.println(e.getMessage());
        }

    }
}
