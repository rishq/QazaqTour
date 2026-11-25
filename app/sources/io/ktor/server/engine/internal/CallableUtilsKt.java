package io.ktor.server.engine.internal;

import ch.qos.logback.core.CoreConstants;
import defpackage.ceh;
import defpackage.cvt;
import defpackage.d3j;
import defpackage.dfh;
import defpackage.fbu;
import defpackage.jz4;
import defpackage.p310;
import defpackage.rbc;
import defpackage.rjk;
import defpackage.u;
import defpackage.ufh;
import defpackage.vfh;
import io.ktor.http.ContentType;
import io.ktor.server.application.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljava/lang/ClassLoader;", "classLoader", "", "fqName", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "", "executeModuleFunction", "(Ljava/lang/ClassLoader;Ljava/lang/String;Lio/ktor/server/application/Application;)V", "Lceh;", "applicationEntryClass", "", "createModuleContainer", "(Lceh;Lio/ktor/server/application/Application;)Ljava/lang/Object;", "R", "instance", "Ldfh;", "entryPoint", "callFunctionWithInjection", "(Ljava/lang/Object;Ldfh;Lio/ktor/server/application/Application;)Ljava/lang/Object;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallableUtilsKt {
    private static final <R> R callFunctionWithInjection(Object obj, dfh dfhVar, Application application) throws Throwable {
        Object environment;
        List parameters = dfhVar.getParameters();
        ArrayList<vfh> arrayList = new ArrayList();
        for (Object obj2 : parameters) {
            if (!((vfh) obj2).G()) {
                arrayList.add(obj2);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (vfh vfhVar : arrayList) {
            if (vfhVar.b() == ufh.INSTANCE) {
                environment = obj;
            } else if (AutoReloadUtilsKt.isApplicationEnvironment(vfhVar)) {
                environment = application.getEnvironment();
            } else {
                if (!AutoReloadUtilsKt.isApplication(vfhVar)) {
                    if (!StringsKt.L(vfhVar.getType().toString(), "Application", false)) {
                        StringBuilder sb = new StringBuilder("Parameter type '");
                        sb.append(vfhVar.getType());
                        sb.append("' of parameter '");
                        String name = vfhVar.getName();
                        if (name == null) {
                            name = "<receiver>";
                        }
                        throw new IllegalArgumentException(u.p(sb, name, "' is not supported"));
                    }
                    Type typeM = d3j.M(vfhVar.getType());
                    Class cls = typeM instanceof Class ? (Class) typeM : null;
                    ClassLoader classLoader = cls != null ? cls.getClassLoader() : null;
                    StringBuilder sb2 = new StringBuilder("Parameter type ");
                    sb2.append(vfhVar.getType());
                    sb2.append(":{");
                    sb2.append(classLoader);
                    sb2.append("} is not supported.Application is loaded as ");
                    sb2.append(AutoReloadUtilsKt.getApplicationClassInstance());
                    ClassLoader classLoader2 = AutoReloadUtilsKt.getApplicationClassInstance().getClassLoader();
                    sb2.append(":{");
                    sb2.append(classLoader2);
                    sb2.append(CoreConstants.CURLY_RIGHT);
                    throw new IllegalArgumentException(sb2.toString());
                }
                environment = application;
            }
            linkedHashMap.put(vfhVar, environment);
        }
        try {
            return (R) dfhVar.callBy(linkedHashMap);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }

    private static final Object createModuleContainer(ceh cehVar, Application application) {
        Object objJ = cehVar.j();
        if (objJ != null) {
            return objJ;
        }
        Collection collectionH = cehVar.h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionH) {
            List parameters = ((dfh) obj).getParameters();
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator it = parameters.iterator();
                while (true) {
                    if (it.hasNext()) {
                        vfh vfhVar = (vfh) it.next();
                        if (!vfhVar.G() && !AutoReloadUtilsKt.isApplicationEnvironment(vfhVar) && !AutoReloadUtilsKt.isApplication(vfhVar)) {
                            break;
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        dfh dfhVarBestFunction = AutoReloadUtilsKt.bestFunction(arrayList);
        if (dfhVarBestFunction != null) {
            return callFunctionWithInjection(null, dfhVarBestFunction, application);
        }
        rbc.h(cehVar, "There are no applicable constructors found in class ");
        return null;
    }

    public static final void executeModuleFunction(ClassLoader classLoader, String str, Application application) {
        Constructor<?> constructor;
        classLoader.getClass();
        str.getClass();
        application.getClass();
        int iX = StringsKt__StringsKt.x(str, new char[]{CoreConstants.DOT, '#'}, StringsKt.P(str));
        if (iX == -1) {
            throw new ReloadingException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Module function cannot be found for the fully qualified name '", str));
        }
        int i = 0;
        String strSubstring = str.substring(0, iX);
        String strSubstring2 = str.substring(iX + 1);
        Class<?> clsLoadClassOrNull = AutoReloadUtilsKt.loadClassOrNull(classLoader, strSubstring);
        if (clsLoadClassOrNull == null) {
            throw new ReloadingException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Module function cannot be found for the fully qualified name '", str));
        }
        Method[] methods = clsLoadClassOrNull.getMethods();
        methods.getClass();
        ArrayList<Method> arrayList = new ArrayList();
        for (Method method : methods) {
            if (Intrinsics.f(method.getName(), strSubstring2) && Modifier.isStatic(method.getModifiers())) {
                arrayList.add(method);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Method method2 : arrayList) {
            method2.getClass();
            dfh dfhVarN = d3j.N(method2);
            if (dfhVarN != null) {
                arrayList2.add(dfhVarN);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (AutoReloadUtilsKt.isApplicableFunction((dfh) obj)) {
                arrayList3.add(obj);
            }
        }
        dfh dfhVarBestFunction = AutoReloadUtilsKt.bestFunction(arrayList3);
        if (dfhVarBestFunction != null) {
            List parameters = dfhVarBestFunction.getParameters();
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator it = parameters.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((vfh) it.next()).b() != ufh.INSTANCE);
            }
            callFunctionWithInjection(null, dfhVarBestFunction, application);
            return;
        }
        try {
            if (Function1.class.isAssignableFrom(clsLoadClassOrNull)) {
                Constructor<?>[] declaredConstructors = clsLoadClassOrNull.getDeclaredConstructors();
                declaredConstructors.getClass();
                if (declaredConstructors.length == 0) {
                    throw new ReloadingException("Module function cannot be instantiated '" + str + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                int length = declaredConstructors.length;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = declaredConstructors[i];
                    if (constructor.getParameterCount() == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (constructor == null) {
                    throw new ReloadingException("Module function with captured variables cannot be instantiated '" + str + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                objNewInstance.getClass();
                p310.e(1, objNewInstance);
                ((Function1) objNewInstance).invoke(application);
                return;
            }
        } catch (NoSuchMethodError unused) {
        }
        ceh cehVarTakeIfNotFacade = AutoReloadUtilsKt.takeIfNotFacade(clsLoadClassOrNull);
        if (cehVarTakeIfNotFacade == null) {
            throw new ReloadingException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Module function cannot be found for the fully qualified name '", str));
        }
        ArrayList arrayListV = cvt.v(cehVarTakeIfNotFacade);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayListV) {
            dfh dfhVar = (dfh) obj2;
            if (Intrinsics.f(dfhVar.getName(), strSubstring2) && AutoReloadUtilsKt.isApplicableFunction(dfhVar)) {
                arrayList4.add(obj2);
            }
        }
        dfh dfhVarBestFunction2 = AutoReloadUtilsKt.bestFunction(arrayList4);
        if (dfhVarBestFunction2 == null) {
            throw new ClassNotFoundException(fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Module function cannot be found for the fully qualified name '", str));
        }
        callFunctionWithInjection(createModuleContainer(cehVarTakeIfNotFacade, application), dfhVarBestFunction2, application);
    }
}
