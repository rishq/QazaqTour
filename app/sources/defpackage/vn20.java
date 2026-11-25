package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class vn20 extends pgj {
    public static boolean e = true;
    public static boolean f = true;
    public static boolean g = true;
    public static boolean h = true;

    public void a0(View view, int i, int i2, int i3, int i4) {
        if (g) {
            try {
                un20.b(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }

    public void b0(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (h) {
                try {
                    un20.d(view, i);
                    return;
                } catch (NoSuchMethodError unused) {
                    h = false;
                    return;
                }
            }
            return;
        }
        if (!pgj.d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                pgj.c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            pgj.d = true;
        }
        Field field = pgj.c;
        if (field != null) {
            try {
                pgj.c.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void c0(View view, Matrix matrix) {
        if (e) {
            try {
                un20.e(view, matrix);
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
    }

    public void d0(ViewGroup viewGroup, Matrix matrix) {
        if (f) {
            try {
                un20.f(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
    }
}
