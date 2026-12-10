package com.example.ldap;

import javax.naming.*;
import javax.naming.directory.*;
import java.util.Hashtable;

public class LdapSearch {

    public static void main(String[] args) throws Exception {

        Hashtable<String, String> env = new Hashtable<>();

        env.put(Context.INITIAL_CONTEXT_FACTORY,
                "com.sun.jndi.ldap.LdapCtxFactory");

        env.put(Context.PROVIDER_URL,
                "ldap://localhost:10389");

        env.put(Context.SECURITY_AUTHENTICATION, "simple");

        env.put(Context.SECURITY_PRINCIPAL,
                "uid=admin,ou=system");

        env.put(Context.SECURITY_CREDENTIALS, "secret");

        DirContext ctx = new InitialDirContext(env);

        try {
            String baseDn = "dc=obuat,dc=corp";
            String filter = "(objectClass=inetOrgPerson)";

            SearchControls controls = new SearchControls();

            controls.setSearchScope(
                    SearchControls.SUBTREE_SCOPE);

            controls.setReturningAttributes(
                    new String[]{"cn", "uid", "mail"});

            NamingEnumeration<SearchResult> results =
                    ctx.search(baseDn, filter, controls);

            try {
                while (results.hasMore()) {
                    SearchResult result = results.next();

                    System.out.println("DN: " +
                            result.getNameInNamespace());

                    System.out.println(result.getAttributes());
                    System.out.println("--------------------");
                }
            } finally {
                results.close();
            }
        } finally {
            ctx.close();
        }
    }
}