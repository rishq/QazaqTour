package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e510 extends roy {
    public static Class i = null;
    public static Constructor j = null;
    public static Method k = null;
    public static Method l = null;
    public static boolean m = false;
    public final Class b;
    public final Constructor c;
    public final Method d;
    public final Method e;
    public final Method f;
    public final Method g;
    public final Method h;

    public e510() throws NoSuchMethodException {
        Method methodZ;
        Constructor<?> constructor;
        Method methodY;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodY = y(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodZ = z(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodZ = null;
            constructor = null;
            methodY = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.b = cls;
        this.c = constructor;
        this.d = methodY;
        this.e = method;
        this.f = method2;
        this.g = method3;
        this.h = methodZ;
    }

    public static boolean u(String str, boolean z, int i2, Object obj) throws NoSuchMethodException {
        x();
        try {
            return ((Boolean) k.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            i1f.q(e);
            return false;
        }
    }

    public static void x() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (m) {
            return;
        }
        m = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        j = constructor;
        i = cls;
        k = method2;
        l = method;
    }

    public static Method y(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public static Method z(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // defpackage.roy
    public final Typeface b(Context context, wqd wqdVar, Resources resources, int i2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        xqd[] xqdVarArr = wqdVar.a;
        Method method = this.d;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        int i3 = 0;
        if (method == null) {
            x();
            try {
                Object objNewInstance2 = j.newInstance(null);
                for (xqd xqdVar : xqdVarArr) {
                    File fileB = dpy.b(context);
                    if (fileB != null) {
                        try {
                            try {
                                inputStreamOpenRawResource = resources.openRawResource(xqdVar.f);
                                try {
                                    boolean zA = dpy.a(fileB, inputStreamOpenRawResource);
                                    if (inputStreamOpenRawResource != null) {
                                        try {
                                            inputStreamOpenRawResource.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    if (!zA) {
                                        fileB.delete();
                                        return null;
                                    }
                                    if (!u(fileB.getPath(), xqdVar.c, xqdVar.b, objNewInstance2)) {
                                        fileB.delete();
                                        return null;
                                    }
                                    fileB.delete();
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (inputStreamOpenRawResource == null) {
                                        throw th2;
                                    }
                                    try {
                                        inputStreamOpenRawResource.close();
                                        throw th2;
                                    } catch (IOException unused2) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStreamOpenRawResource = null;
                            }
                        } catch (RuntimeException unused3) {
                            fileB.delete();
                            return null;
                        } catch (Throwable th4) {
                            fileB.delete();
                            throw th4;
                        }
                    }
                }
                x();
                try {
                    Object objNewInstance3 = Array.newInstance((Class<?>) i, 1);
                    Array.set(objNewInstance3, 0, objNewInstance2);
                    return (Typeface) l.invoke(null, objNewInstance3);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    i1f.q(e);
                    return null;
                }
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
                i1f.q(e2);
                return null;
            }
        }
        try {
            objNewInstance = this.c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused4) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int length = xqdVarArr.length;
            while (i3 < length) {
                xqd xqdVar2 = xqdVarArr[i3];
                e510 e510Var = this;
                Context context2 = context;
                if (e510Var.t(context2, objNewInstance, xqdVar2.a, xqdVar2.e, xqdVar2.b, xqdVar2.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(xqdVar2.d))) {
                    i3++;
                    this = e510Var;
                    context = context2;
                } else {
                    try {
                        e510Var.g.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused5) {
                    }
                }
            }
            e510 e510Var2 = this;
            if (e510Var2.w(objNewInstance)) {
                return e510Var2.v(objNewInstance);
            }
        }
        return null;
    }

    @Override // defpackage.roy
    public final Typeface c(Context context, ird[] irdVarArr, int i2) throws IOException {
        Object objNewInstance;
        Typeface typefaceV;
        boolean zBooleanValue;
        if (irdVarArr.length >= 1) {
            Method method = this.d;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (ird irdVar : irdVarArr) {
                        if (irdVar.f == 0) {
                            Uri uri = irdVar.a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, dpy.d(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.c.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = irdVarArr.length;
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            Method method2 = this.g;
                            if (i3 >= length) {
                                if (!z) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!w(objNewInstance) || (typefaceV = v(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceV, i2);
                            }
                            ird irdVar2 = irdVarArr[i3];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(irdVar2.a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.e.invoke(objNewInstance, byteBuffer, Integer.valueOf(irdVar2.b), null, Integer.valueOf(irdVar2.c), Integer.valueOf(irdVar2.d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z = true;
                            }
                            i3++;
                            z = z;
                        }
                    }
                } else {
                    int i4 = (i2 & 1) == 0 ? 400 : 700;
                    boolean z2 = (i2 & 2) != 0;
                    int i5 = Integer.MAX_VALUE;
                    ird irdVar3 = null;
                    for (ird irdVar4 : irdVarArr) {
                        int iAbs = (Math.abs(irdVar4.c - i4) * 2) + (irdVar4.d == z2 ? 0 : 1);
                        if (irdVar3 == null || i5 > iAbs) {
                            irdVar3 = irdVar4;
                            i5 = iAbs;
                        }
                    }
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(irdVar3.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(irdVar3.c).setItalic(irdVar3.d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // defpackage.roy
    public final Typeface e(Context context, Resources resources, int i2, String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        Method method = this.d;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                objNewInstance = this.c.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                if (!t(context, objNewInstance, str, 0, -1, -1, null)) {
                    try {
                        this.g.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else if (w(objNewInstance)) {
                    return v(objNewInstance);
                }
            }
        } else {
            File fileB = dpy.b(context);
            try {
                if (fileB != null) {
                    try {
                        inputStreamOpenRawResource = resources.openRawResource(i2);
                        try {
                            boolean zA = dpy.a(fileB, inputStreamOpenRawResource);
                            if (inputStreamOpenRawResource != null) {
                                try {
                                    inputStreamOpenRawResource.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (!zA) {
                                fileB.delete();
                                return null;
                            }
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(fileB.getPath());
                            fileB.delete();
                            return typefaceCreateFromFile;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            if (inputStreamOpenRawResource == null) {
                                throw th2;
                            }
                            try {
                                inputStreamOpenRawResource.close();
                                throw th2;
                            } catch (IOException unused4) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamOpenRawResource = null;
                    }
                }
            } catch (RuntimeException unused5) {
                return null;
            } finally {
                fileB.delete();
            }
        }
        return null;
    }

    public final boolean t(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.d.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Typeface v(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.h.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            i1f.q(e);
            return null;
        }
    }

    public final boolean w(Object obj) {
        try {
            return ((Boolean) this.f.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }
}
