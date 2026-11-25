package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oy3 {
    public final Context a;
    public final ly3 b;
    public final ar2 c;
    public final a54 d;
    public final r34 e;
    public final vi9 f;
    public final long g;
    public final q54 i;
    public final f04 j;
    public final t44 k;
    public final HashMap h = new HashMap();
    public final Object l = new Object();
    public ArrayList m = new ArrayList();

    public oy3(Context context, ar2 ar2Var, t44 t44Var, long j, q54 q54Var, zxm zxmVar) throws InitializationException {
        this.a = context;
        this.c = ar2Var;
        r34 r34VarA = r34.a(context);
        this.e = r34VarA;
        this.f = vi9.b(context);
        ly3 ly3Var = new ly3(r34VarA);
        this.b = ly3Var;
        a54 a54Var = new a54(ly3Var);
        this.d = a54Var;
        synchronized (ly3Var.a) {
            ly3Var.c.add(a54Var);
        }
        this.g = j;
        this.i = q54Var;
        this.k = t44Var;
        try {
            List listAsList = Arrays.asList(r34VarA.c());
            this.j = new f04(listAsList, r34VarA, ar2Var.a);
            e(listAsList);
        } catch (CameraAccessExceptionCompat e) {
            throw new InitializationException(new CameraUnavailableException(e));
        }
    }

    public final LinkedHashSet a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.l) {
            linkedHashSet = new LinkedHashSet(this.m);
        }
        return linkedHashSet;
    }

    public final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.equals("0") || str.equals("1")) {
                arrayList2.add(str);
            } else if (khg.t0(this.e, str)) {
                arrayList2.add(str);
            } else {
                chj.D("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList2;
    }

    public final bz3 c(String str) throws CameraUnavailableException {
        synchronized (this.l) {
            if (!this.m.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        Context context = this.a;
        r34 r34Var = this.e;
        cz3 cz3VarD = d(str);
        ly3 ly3Var = this.b;
        a54 a54Var = this.d;
        ar2 ar2Var = this.c;
        return new bz3(context, r34Var, str, cz3VarD, ly3Var, a54Var, ar2Var.a, ar2Var.b, this.f, this.g, this.i);
    }

    public final cz3 d(String str) throws CameraUnavailableException {
        HashMap map = this.h;
        try {
            cz3 cz3Var = (cz3) map.get(str);
            if (cz3Var != null) {
                return cz3Var;
            }
            cz3 cz3Var2 = new cz3(this.e, str);
            map.put(str, cz3Var2);
            return cz3Var2;
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    public final void e(List list) throws InitializationException {
        try {
            ArrayList arrayListB = b(iym.E(this, this.k, new ArrayList(list)));
            synchronized (this.l) {
                try {
                    if (this.m.equals(arrayListB)) {
                        return;
                    }
                    chj.D("Camera2CameraFactory", "Updated available camera list: " + this.m + " -> " + arrayListB);
                    this.m = arrayListB;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InitializationException e) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e);
            throw e;
        }
    }
}
