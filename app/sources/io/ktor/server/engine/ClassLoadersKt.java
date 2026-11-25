package io.ktor.server.engine;

import ch.qos.logback.core.CoreConstants;
import defpackage.hug;
import defpackage.jaa;
import defpackage.jz4;
import defpackage.nuv;
import defpackage.oug;
import defpackage.oz4;
import defpackage.w52;
import defpackage.y9a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljava/lang/ClassLoader;", "", "Ljava/net/URL;", "allURLs", "(Ljava/lang/ClassLoader;)Ljava/util/Set;", "", "urlClassPath", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "urlClassPathByPackagesList", "Ljava/lang/Class;", "Ljava/lang/reflect/Field;", "findURLClassPathField", "(Ljava/lang/Class;)Ljava/lang/reflect/Field;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ClassLoadersKt {
    public static final Set<URL> allURLs(ClassLoader classLoader) {
        Set<URL> setAllURLs;
        classLoader.getClass();
        ClassLoader parent = classLoader.getParent();
        if (parent == null || (setAllURLs = allURLs(parent)) == null) {
            setAllURLs = jaa.b;
        }
        if (!(classLoader instanceof URLClassLoader)) {
            List<URL> listUrlClassPath = urlClassPath(classLoader);
            return listUrlClassPath == null ? setAllURLs : nuv.h(setAllURLs, listUrlClassPath);
        }
        URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
        uRLs.getClass();
        return nuv.h(CollectionsKt.Q0(w52.v(uRLs)), setAllURLs);
    }

    private static final Field findURLClassPathField(Class<?> cls) {
        Field field;
        Field fieldFindURLClassPathField;
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                field = null;
                break;
            }
            field = declaredFields[i];
            if (Intrinsics.f(field.getName(), "ucp") && field.getType().getSimpleName().equals("URLClassPath")) {
                break;
            }
            i++;
        }
        if (field != null) {
            return field;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || (fieldFindURLClassPathField = findURLClassPathField(superclass)) == null) {
            return null;
        }
        return fieldFindURLClassPathField;
    }

    private static final List<URL> urlClassPath(ClassLoader classLoader) {
        Method method;
        try {
            try {
                Field fieldFindURLClassPathField = findURLClassPathField(classLoader.getClass());
                if (fieldFindURLClassPathField == null) {
                    return null;
                }
                fieldFindURLClassPathField.setAccessible(true);
                Object obj = fieldFindURLClassPathField.get(classLoader);
                if (obj == null || (method = obj.getClass().getMethod("getURLs", null)) == null) {
                    return null;
                }
                method.setAccessible(true);
                URL[] urlArr = (URL[]) method.invoke(obj, null);
                if (urlArr != null) {
                    return w52.X(urlArr);
                }
                return null;
            } catch (Throwable unused) {
                return urlClassPathByPackagesList(classLoader);
            }
        } catch (Throwable unused2) {
            return null;
        }
        return null;
    }

    private static final List<URL> urlClassPathByPackagesList(ClassLoader classLoader) throws IOException {
        Iterable list;
        List<String> listPackagesList = new ClassLoaderDelegate(classLoader).packagesList();
        ArrayList<String> arrayList = new ArrayList(jz4.q(10, listPackagesList));
        Iterator<T> it = listPackagesList.iterator();
        while (it.hasNext()) {
            arrayList.add(c.r((String) it.next(), CoreConstants.DOT, '/'));
        }
        HashSet hashSet = new HashSet();
        for (String str : arrayList) {
            List listB0 = StringsKt.b0(str, new char[]{'/'});
            IntRange intRange = new IntRange(1, listB0.size(), 1);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, intRange));
            Iterator it2 = intRange.iterator();
            while (((oug) it2).d) {
                arrayList2.add(CollectionsKt.b0(listB0.subList(0, ((hug) it2).nextInt()), "/", null, null, null, 62));
            }
            oz4.w(hashSet, CollectionsKt.t0(arrayList2, str));
        }
        ArrayList arrayListT0 = CollectionsKt.t0(CollectionsKt.B0(hashSet, new Comparator() { // from class: io.ktor.server.engine.ClassLoadersKt$urlClassPathByPackagesList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String str2 = (String) t;
                int i = 0;
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    if (str2.charAt(i2) == '/') {
                        i++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                String str3 = (String) t2;
                int i3 = 0;
                for (int i4 = 0; i4 < str3.length(); i4++) {
                    if (str3.charAt(i4) == '/') {
                        i3++;
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(i3));
            }
        }), "");
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayListT0.iterator();
        while (it3.hasNext()) {
            Enumeration<URL> resources = classLoader.getResources((String) it3.next());
            if (resources != null) {
                list = Collections.list(resources);
                list.getClass();
            } else {
                list = y9a.b;
            }
            oz4.w(arrayList3, list);
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            String path = ((URL) obj).getPath();
            path.getClass();
            if (hashSet2.add(StringsKt.m0('!', path, path))) {
                arrayList4.add(obj);
            }
        }
        return arrayList4;
    }
}
