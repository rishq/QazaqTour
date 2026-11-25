package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fk {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        ck ckVar = (ck) this.e.get(str);
        if ((ckVar != null ? ckVar.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                ckVar.a.a(ckVar.b.c(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new ActivityResult(intent, i2));
        return true;
    }

    public abstract void b(int i, vj vjVar, Object obj, pxm pxmVar);

    public final ek c(String str, vj vjVar, uj ujVar) {
        str.getClass();
        e(str);
        this.e.put(str, new ck(vjVar, ujVar));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            ujVar.a(obj);
        }
        Bundle bundle = this.g;
        ActivityResult activityResult = (ActivityResult) oo3.L(bundle, str, ActivityResult.class);
        if (activityResult != null) {
            bundle.remove(str);
            ujVar.a(vjVar.c(activityResult.c, activityResult.b));
        }
        return new ek(this, str, vjVar, (byte) 1);
    }

    public final ek d(final String str, l8i l8iVar, final vj vjVar, final uj ujVar) {
        str.getClass();
        l8iVar.getClass();
        vjVar.getClass();
        ujVar.getClass();
        m7i lifecycle = l8iVar.getLifecycle();
        if (lifecycle.b().isAtLeast(k7i.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(l8iVar);
            k7i k7iVarB = lifecycle.b();
            sb.append(" is attempting to register while current state is ");
            sb.append(k7iVarB);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        e(str);
        LinkedHashMap linkedHashMap = this.c;
        dk dkVar = (dk) linkedHashMap.get(str);
        if (dkVar == null) {
            dkVar = new dk(lifecycle);
        }
        f8i f8iVar = new f8i() { // from class: ak
            @Override // defpackage.f8i
            public final void z4(l8i l8iVar2, j7i j7iVar) {
                j7i j7iVar2 = j7i.ON_START;
                fk fkVar = this.b;
                String str2 = str;
                if (j7iVar2 != j7iVar) {
                    if (j7i.ON_STOP == j7iVar) {
                        fkVar.e.remove(str2);
                        return;
                    } else {
                        if (j7i.ON_DESTROY == j7iVar) {
                            fkVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = fkVar.e;
                Bundle bundle = fkVar.g;
                LinkedHashMap linkedHashMap3 = fkVar.f;
                vj vjVar2 = vjVar;
                uj ujVar2 = ujVar;
                linkedHashMap2.put(str2, new ck(vjVar2, ujVar2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    ujVar2.a(obj);
                }
                ActivityResult activityResult = (ActivityResult) oo3.L(bundle, str2, ActivityResult.class);
                if (activityResult != null) {
                    bundle.remove(str2);
                    ujVar2.a(vjVar2.c(activityResult.c, activityResult.b));
                }
            }
        };
        dkVar.a.a(f8iVar);
        dkVar.b.add(f8iVar);
        linkedHashMap.put(str, dkVar);
        return new ek(this, str, vjVar, (byte) 0);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : vlv.d(new bk((byte) 0))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        wg3.r("Sequence contains no element matching the predicate.");
    }

    public final void f(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbU = u.u("Dropping pending result for request ", str, ": ");
            sbU.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbU.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) oo3.L(bundle, str, ActivityResult.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        dk dkVar = (dk) linkedHashMap2.get(str);
        if (dkVar != null) {
            ArrayList arrayList = dkVar.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                dkVar.a.c((f8i) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
