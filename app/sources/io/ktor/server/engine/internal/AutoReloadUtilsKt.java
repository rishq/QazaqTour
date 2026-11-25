package io.ktor.server.engine.internal;

import defpackage.ceh;
import defpackage.d3j;
import defpackage.dfh;
import defpackage.ed5;
import defpackage.ij;
import defpackage.iz4;
import defpackage.mwr;
import defpackage.tos;
import defpackage.ufh;
import defpackage.vfh;
import io.ktor.http.LinkHeader;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.file.WatchEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a!\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\"\u0004\b\u0000\u0010\u000f*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"&\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001d0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\" \u0010(\u001a\b\u0012\u0004\u0012\u00020'0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&¨\u0006*"}, d2 = {"Lvfh;", "parameter", "", "isApplicationEnvironment", "(Lvfh;)Z", "isApplication", "Ljava/lang/ClassLoader;", "", "name", "Ljava/lang/Class;", "loadClassOrNull", "(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;", LinkHeader.Parameters.Type, "isParameterOfType", "(Lvfh;Ljava/lang/Class;)Z", "R", "", "Ldfh;", "bestFunction", "(Ljava/util/List;)Ldfh;", "isApplicableFunction", "(Ldfh;)Z", "Lceh;", "takeIfNotFacade", "(Ljava/lang/Class;)Lceh;", "Ljava/nio/file/WatchEvent$Modifier;", "get_com_sun_nio_file_SensitivityWatchEventModifier_HIGH", "()Ljava/nio/file/WatchEvent$Modifier;", "Ljava/lang/ThreadLocal;", "", "currentStartupModules", "Ljava/lang/ThreadLocal;", "getCurrentStartupModules", "()Ljava/lang/ThreadLocal;", "Lio/ktor/server/application/ApplicationEnvironment;", "ApplicationEnvironmentClassInstance", "Ljava/lang/Class;", "getApplicationEnvironmentClassInstance", "()Ljava/lang/Class;", "Lio/ktor/server/application/Application;", "ApplicationClassInstance", "getApplicationClassInstance", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AutoReloadUtilsKt {
    private static final ThreadLocal<List<String>> currentStartupModules = new ThreadLocal<>();
    private static final Class<ApplicationEnvironment> ApplicationEnvironmentClassInstance = ApplicationEnvironment.class;
    private static final Class<Application> ApplicationClassInstance = Application.class;

    public static final <R> dfh bestFunction(List<? extends dfh> list) {
        list.getClass();
        return (dfh) CollectionsKt.f0(CollectionsKt.B0(list, ed5.a(new ij((byte) 6), new ij((byte) 7), new ij((byte) 8))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable bestFunction$lambda$1(dfh dfhVar) {
        dfhVar.getClass();
        boolean z = false;
        if (!dfhVar.getParameters().isEmpty() && isApplication((vfh) dfhVar.getParameters().get(0))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable bestFunction$lambda$3(dfh dfhVar) {
        dfhVar.getClass();
        List parameters = dfhVar.getParameters();
        int i = 0;
        if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                if (!((vfh) it.next()).G() && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        return Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable bestFunction$lambda$4(dfh dfhVar) {
        dfhVar.getClass();
        return Integer.valueOf(dfhVar.getParameters().size());
    }

    public static final Class<Application> getApplicationClassInstance() {
        return ApplicationClassInstance;
    }

    public static final Class<ApplicationEnvironment> getApplicationEnvironmentClassInstance() {
        return ApplicationEnvironmentClassInstance;
    }

    public static final ThreadLocal<List<String>> getCurrentStartupModules() {
        return currentStartupModules;
    }

    public static final WatchEvent.Modifier get_com_sun_nio_file_SensitivityWatchEventModifier_HIGH() {
        if (System.getenv("ANDROID_DATA") != null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.sun.nio.file.SensitivityWatchEventModifier");
            Object obj = cls.getField("HIGH").get(cls);
            if (obj instanceof WatchEvent.Modifier) {
                return (WatchEvent.Modifier) obj;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final boolean isApplicableFunction(dfh dfhVar) {
        dfhVar.getClass();
        if (dfhVar.isOperator() || dfhVar.isInfix() || dfhVar.isInline() || dfhVar.isAbstract() || dfhVar.isSuspend()) {
            return false;
        }
        vfh vfhVarI = mwr.I(dfhVar);
        if (vfhVarI != null && !isApplication(vfhVarI) && !isApplicationEnvironment(vfhVarI)) {
            return false;
        }
        Method methodL = d3j.L(dfhVar);
        if (methodL != null) {
            if (methodL.isSynthetic()) {
                return false;
            }
            if (Modifier.isStatic(methodL.getModifiers()) && dfhVar.getParameters().isEmpty()) {
                return false;
            }
        }
        List<vfh> parameters = dfhVar.getParameters();
        if ((parameters instanceof Collection) && parameters.isEmpty()) {
            return true;
        }
        for (vfh vfhVar : parameters) {
            if (!isApplication(vfhVar) && !isApplicationEnvironment(vfhVar) && vfhVar.b() != ufh.INSTANCE && !vfhVar.G()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isApplication(vfh vfhVar) {
        vfhVar.getClass();
        return isParameterOfType(vfhVar, ApplicationClassInstance);
    }

    public static final boolean isApplicationEnvironment(vfh vfhVar) {
        vfhVar.getClass();
        return isParameterOfType(vfhVar, ApplicationEnvironmentClassInstance);
    }

    public static final boolean isParameterOfType(vfh vfhVar, Class<?> cls) {
        vfhVar.getClass();
        cls.getClass();
        Type typeM = d3j.M(vfhVar.getType());
        Class<?> cls2 = typeM instanceof Class ? (Class) typeM : null;
        if (cls2 != null) {
            return cls.isAssignableFrom(cls2);
        }
        return false;
    }

    public static final Class<?> loadClassOrNull(ClassLoader classLoader, String str) {
        classLoader.getClass();
        str.getClass();
        try {
            return classLoader.loadClass(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final ceh takeIfNotFacade(Class<?> cls) {
        cls.getClass();
        Metadata metadata = (Metadata) cls.getAnnotation(Metadata.class);
        if (metadata == null || metadata.k() != 1) {
            metadata = null;
        }
        if (metadata != null) {
            return tos.a.b(cls);
        }
        return null;
    }
}
