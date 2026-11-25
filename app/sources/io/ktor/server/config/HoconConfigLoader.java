package io.ktor.server.config;

import com.typesafe.config.ConfigException;
import com.typesafe.config.b;
import defpackage.d6e;
import defpackage.e2;
import defpackage.ecw;
import defpackage.et5;
import defpackage.hr5;
import defpackage.ir5;
import defpackage.jcw;
import defpackage.lp3;
import defpackage.lr5;
import defpackage.pr5;
import defpackage.qr5;
import defpackage.rr5;
import defpackage.sop;
import defpackage.t0b;
import defpackage.wbw;
import defpackage.y1e;
import defpackage.yll;
import defpackage.yop;
import java.io.File;
import kotlin.Metadata;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/config/HoconConfigLoader;", "Lio/ktor/server/config/ConfigLoader;", "<init>", "()V", "", "path", "Lio/ktor/server/config/ApplicationConfig;", "load", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HoconConfigLoader implements ConfigLoader {
    @Override // io.ktor.server.config.ConfigLoader
    public ApplicationConfig load(String path) {
        wbw wbwVarH;
        wbw wbwVar;
        if (path != null) {
            if (c.m(path, ".conf", false) || c.m(path, ".json", false) || c.m(path, ".properties", false)) {
            }
            return null;
        }
        path = "application.conf";
        if (Thread.currentThread().getContextClassLoader().getResource(path) != null) {
            lp3 lp3Var = new lp3((et5) null, (String) null, true, (y1e) null, (ClassLoader) null);
            b bVar = new b();
            if (Thread.currentThread().getContextClassLoader() == null) {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader == null) {
                    yll.n("Context class loader is not set for the current thread; if Thread.currentThread().getContextClassLoader() returns null, you must pass a ClassLoader explicitly to ConfigFactory.load", null);
                    return null;
                }
                lp3Var = new lp3((et5) null, (String) null, true, (y1e) null, contextClassLoader);
            }
            ecw ecwVar = qr5.a;
            wbw wbwVar2 = ((e2) jcw.a(new ir5(), path, lp3Var)).c;
            ClassLoader contextClassLoader2 = (ClassLoader) lp3Var.f;
            if (contextClassLoader2 == null) {
                contextClassLoader2 = Thread.currentThread().getContextClassLoader();
            }
            if (Boolean.parseBoolean(System.getProperties().getProperty("config.override_with_env_vars"))) {
                try {
                    try {
                        wbwVar = lr5.a.c.b.N(pr5.a.c).c;
                    } catch (ExceptionInInitializerError e) {
                        throw rr5.b(e);
                    }
                } catch (ExceptionInInitializerError e2) {
                    throw rr5.b(e2);
                }
            } else {
                try {
                    wbwVar = pr5.a.c;
                } catch (ExceptionInInitializerError e3) {
                    throw rr5.b(e3);
                }
            }
            wbw wbwVar3 = wbwVar.b.N(wbwVar2).c;
            try {
                qr5.a(contextClassLoader2, "defaultReference", new hr5(contextClassLoader2, (byte) 0));
                wbw wbwVar4 = wbwVar3.b.N(qr5.a(contextClassLoader2, "unresolvedReference", new hr5(contextClassLoader2, (byte) 1))).c;
                wbwVarH = wbwVar4.h(wbwVar4, bVar);
            } catch (ConfigException.UnresolvedSubstitution e4) {
                throw new ConfigException.UnresolvedSubstitution(e4, e4.b, d6e.B("Could not resolve substitution in reference.conf to a value: ", e4.c, ". All reference.conf files are required to be fully, independently resolvable, and should not require the presence of values for substitutions from further up the hierarchy."));
            }
        } else {
            File file = new File(path);
            if (file.exists()) {
                lp3 lp3Var2 = new lp3((et5) null, (String) null, true, (y1e) null, (ClassLoader) null);
                t0b t0bVar = yop.d;
                wbwVarH = new sop(file, lp3Var2).g().c;
            } else {
                wbwVarH = null;
            }
        }
        if (wbwVarH != null) {
            return new HoconApplicationConfig(wbwVarH.h(wbwVarH, new b()));
        }
        return null;
    }
}
