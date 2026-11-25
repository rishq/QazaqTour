package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wearable.internal.zzhg;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s3x implements x3e, q96, x3o, Expected.Action, nyq, b6o, OnCompleteListener, ga3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s3x(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        e3y e3yVar = (e3y) this.c;
        ArrayList arrayList = e3yVar.b;
        f530 f530Var = i530Var.a;
        zng zngVarB = zng.b(f530Var.i(519), f530Var.i(64));
        zng zngVarB2 = zng.b(f530Var.j(519), f530Var.j(64));
        if (!zngVarB.equals(e3yVar.c) || !zngVarB2.equals(e3yVar.d)) {
            e3yVar.c = zngVarB;
            e3yVar.d = zngVarB2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ukr ukrVar = (ukr) arrayList.get(size);
                ukrVar.c = zngVarB;
                ukrVar.d = zngVarB2;
                ukrVar.c();
            }
        }
        return i530Var;
    }

    public float a(float f) {
        return ((r5x) this.c).k.b() * f;
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        ((nfg) this.c).b((u17) obj);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (lgw) ((e43) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (njn) ((mdw) obj2).invoke(obj);
            case 2:
                obj.getClass();
                return (Pair) ((lqw) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (lgw) ((m0c) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (t3x) ((lqw) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (njn) ((qks) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (Pair) ((mdw) obj2).invoke(obj);
            case 7:
            case 8:
            case 9:
            case 12:
            case 13:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            default:
                obj.getClass();
                return (fet) ((mzz) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (n56) ((o0x) obj2).invoke(obj);
            case 11:
                obj.getClass();
                ((lqw) obj2).invoke(obj);
                return whn.b;
            case 14:
                obj.getClass();
                return (xd5) ((lqw) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (lgw) ((fmy) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (Long) ((bz0) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (d7s) ((fmy) obj2).invoke(obj);
            case 24:
                wtz wtzVar = TrailDetailsFragment.A2;
                obj.getClass();
                return (xd5) ((y5z) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return (fet) ((mzz) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return (njn) ((lzz) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (njn) ((nzz) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (lgw) ((lzz) obj2).invoke(obj);
        }
    }

    @Override // defpackage.b6o
    public void b() {
        euw euwVar = (euw) this.c;
        kbz kbzVar = (kbz) euwVar.f;
        boolean z = !kbzVar.e;
        BasePhotoFragment basePhotoFragment = (BasePhotoFragment) euwVar.d;
        if (basePhotoFragment != null) {
            basePhotoFragment.c0(z);
        }
        euwVar.u(z);
        kbzVar.e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ?? arrayList;
        Set setG;
        odz odzVar = (odz) this.c;
        task.getClass();
        if (task.isSuccessful()) {
            odzVar.s.set(((Map) task.getResult()).containsKey("wear"));
            odzVar.t.set(((Map) task.getResult()).containsKey("message_client"));
            AtomicReference atomicReference = odzVar.u;
            t74 t74Var = (t74) ((Map) task.getResult()).get("wear");
            if (t74Var == null || (setG = t74Var.G()) == null) {
                arrayList = y9a.b;
            } else {
                Set set = setG;
                arrayList = new ArrayList(jz4.q(10, set));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((zzhg) it.next()).b);
                }
            }
            atomicReference.set(arrayList);
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        mhy mhyVar = (mhy) this.c;
        mhyVar.getClass();
        ((None) obj).getClass();
        if (mhyVar.a != null) {
            MapboxLogger.logD("TerrainStateApplier", "Added terrain: " + mhyVar);
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 17:
                obj.getClass();
                return ((Boolean) ((ng2) obj2).invoke(obj)).booleanValue();
            case 18:
            default:
                obj.getClass();
                return ((Boolean) ((fmy) obj2).invoke(obj)).booleanValue();
            case 19:
                obj.getClass();
                return ((Boolean) ((fmy) obj2).invoke(obj)).booleanValue();
        }
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        xhw xhwVar = (xhw) this.c;
        kez kezVar = (kez) obj;
        kezVar.getClass();
        obj2.getClass();
        return (kez) xhwVar.invoke(kezVar, obj2);
    }
}
