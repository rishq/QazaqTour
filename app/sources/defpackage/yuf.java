package defpackage;

import android.graphics.Shader;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.viewpager2.widget.ViewPager2;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.apiclient.ServiceUsersV4;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.mapbox.maps.IndoorFloor;
import com.mapbox.maps.IndoorManager;
import com.mapbox.maps.IndoorState;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yuf implements IndoorManager.OnIndoorUpdatedCallback, iw3, hoi, cm9, iyo, c1g, hu5, x3e, mzn, ov8, t8 {
    public final /* synthetic */ byte b;
    public Object c;

    public yuf(byte b) {
        this.b = b;
        switch (b) {
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                break;
            default:
                this.c = (ExtraCroppingQuirk) lb9.a.d(ExtraCroppingQuirk.class);
                break;
        }
    }

    public static wqv A(zpa zpaVar) {
        long j = zpaVar.d * 1000000;
        String str = zpaVar.e;
        Map map = zpaVar.f;
        int iD = D(zpaVar.g);
        String str2 = zpaVar.h;
        String str3 = zpaVar.i;
        pe8 pe8Var = zpaVar.j;
        return new wqv(j, str, map, iD, str2, str3, new grv(pe8Var.a, pe8Var.b, Math.max(0, pe8Var.c)));
    }

    public static pqv B(bqa bqaVar) {
        long j = bqaVar.b * 1000000;
        String str = bqaVar.c;
        String str2 = bqaVar.d;
        String str3 = bqaVar.e;
        String str4 = bqaVar.f;
        pe8 pe8Var = bqaVar.g;
        return new pqv(j, str, str2, str3, str4, new grv(pe8Var.a, pe8Var.b, Math.max(0, pe8Var.c)));
    }

    public static int D(int i) {
        if (i == 1 || i == 2) {
            return 0;
        }
        if (i == 3) {
            return 1;
        }
        if (i != 4) {
            return i != 5 ? 2 : 4;
        }
        return 3;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        lbq lbqVar = (lbq) obj;
        lbqVar.getClass();
        Object obj2 = ((c8q) this.c).c.get();
        obj2.getClass();
        return new v8q(lbqVar, (w9q) obj2);
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        byte b = this.b;
        str.getClass();
        str2.getClass();
        switch (b) {
            case 12:
                ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) this.c;
                int i = ParkDetailsActivity.A;
                q06.a((q06) parkDetailsActivity.z.getValue(), "ParkDetailsActivity", str, str2);
                return;
            default:
                q06 q06Var = ((TrailDetailsFragment) this.c).w2;
                if (q06Var != null) {
                    q06.a(q06Var, "TrailDetailsFragment", str, str2);
                    return;
                } else {
                    Intrinsics.l("connectionDialogDelegate");
                    throw null;
                }
        }
    }

    @Override // defpackage.hu5
    public void Q() {
        ((ngr) ((vqt) this.c).b).invoke();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        ((ihn) this.c).a();
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        return ((mqe) ((zmk) this.c).d).apply((Object) new Object[]{obj});
    }

    public Shader b() {
        return (Shader) this.c;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        cj9Var.getClass();
    }

    @Override // defpackage.iw3
    public void d(wv3 wv3Var, lbt lbtVar) {
        boolean zB = lbtVar.a.b();
        d74 d74Var = (d74) this.c;
        if (zB) {
            ect ectVar = gct.c;
            d74Var.resumeWith(lbtVar.b);
        } else {
            ect ectVar2 = gct.c;
            d74Var.resumeWith(new fct(new HttpException(lbtVar)));
        }
    }

    @Override // defpackage.ov8
    public void e() {
        ((dbz) this.c).c.u.B6();
    }

    @Override // defpackage.c1g
    public String f() {
        return ((t4w) ((aih) this.c)).e("io.embrace.javascript.patch");
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        obj.getClass();
        ((ihn) this.c).c(obj);
    }

    @Override // defpackage.cm9
    public void i(String str) {
        switch (this.b) {
            case 12:
                try {
                    ErrorDialog errorDialog = new ErrorDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("ERROR_MESSAGE", str);
                    errorDialog.setArguments(bundle);
                    errorDialog.b0(((ParkDetailsActivity) this.c).getSupportFragmentManager(), "ErrorDialog");
                } catch (IllegalStateException e) {
                    y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
                    return;
                }
                break;
            default:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.c;
                try {
                    ErrorDialog errorDialog2 = new ErrorDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("ERROR_MESSAGE", str);
                    errorDialog2.setArguments(bundle2);
                    errorDialog2.b0(trailDetailsFragment.getChildFragmentManager(), "ErrorDialog");
                } catch (IllegalStateException e2) {
                    tfj.h(trailDetailsFragment.getTelemetry().a(), "MapLayerMenuSheetFragment", rr4.l("Unable to display error: ", str), e2, null, null, 24);
                }
                break;
        }
    }

    @Override // defpackage.c1g
    public void k(sxs sxsVar) {
        sxsVar.invoke();
    }

    @Override // defpackage.hoi
    public void l(int i, int i2) {
        Log.d("PagedGroupItem", "onInserted. Position: " + i + " Count: " + i2);
        cyo cyoVar = (cyo) this.c;
        y72 y72Var = cyoVar.j;
        if (i > cyoVar.n()) {
            cyoVar.i.A(new eyo(d6e.l("Attempt to insert group from out of bounds index ", i, cyoVar.n(), ", groupCount: ")));
        }
        ArrayList arrayList = new ArrayList();
        int i3 = i2 + i;
        for (int i4 = i; i4 < i3; i4++) {
            lwo lwoVar = (lwo) y72Var.g.get();
            if (i4 < (lwoVar != null ? lwoVar.f() : y72Var.h.d.f())) {
                lwo lwoVar2 = (lwo) y72Var.g.get();
                Object objP = lwoVar2 != null ? uwm.p(lwoVar2, i4) : y72Var.h.d.b(i4);
                if (objP != null) {
                    arrayList.add(cyoVar.h.C(objP));
                }
            }
        }
        if (i >= cyoVar.n()) {
            cyoVar.l(arrayList);
            return;
        }
        ArrayList arrayList2 = cyoVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t7f) it.next()).g(cyoVar);
        }
        arrayList2.addAll(i, arrayList);
        cyoVar.s(yg8.G(arrayList2.subList(0, i)) + cyoVar.p(), yg8.G(arrayList));
        cyoVar.t();
    }

    @Override // defpackage.hoi
    public void m(int i, int i2) {
        Log.d("PagedGroupItem", "onRemoved. Position: " + i + " Count: " + i2);
        cyo cyoVar = (cyo) this.c;
        if (i >= cyoVar.n()) {
            cyoVar.i.A(new gyo(d6e.l("Attempt to remove group from out of bounds index ", i, cyoVar.n(), ", groupCount: ")));
        }
        ArrayList arrayList = new ArrayList();
        int iMin = Math.min(cyoVar.n(), i2 + i);
        while (i < iMin) {
            t7f t7fVarM = cyoVar.m(i);
            t7fVarM.getClass();
            arrayList.add(t7fVarM);
            i++;
        }
        cyoVar.u(arrayList);
    }

    @Override // defpackage.c1g
    public void n(String str) {
        ((t4w) ((aih) this.c)).b(new nln(str, HttpConstants.CR));
    }

    @Override // defpackage.hoi
    public void o(int i, int i2, Object obj) {
        Log.d("PagedGroupItem", "onChanged. Position: " + i + " Count: " + i2);
        cyo cyoVar = (cyo) this.c;
        y72 y72Var = cyoVar.j;
        if (i >= cyoVar.n()) {
            cyoVar.i.A(new dyo(d6e.l("Attempt to change group at out of bounds index ", i, cyoVar.n(), ", groupCount: ")));
        }
        int i3 = i2 + i;
        while (i < i3) {
            lwo lwoVar = (lwo) y72Var.g.get();
            if (i < (lwoVar != null ? lwoVar.f() : y72Var.h.d.f())) {
                lwo lwoVar2 = (lwo) y72Var.g.get();
                Object objP = lwoVar2 != null ? uwm.p(lwoVar2, i) : y72Var.h.d.b(i);
                if (objP != null) {
                    t7f t7fVarM = cyoVar.m(i);
                    iyo iyoVar = cyoVar.h;
                    t7fVarM.getClass();
                    Object objS = iyoVar.s((u7f) t7fVarM, objP);
                    if (iyoVar.h()) {
                        cyoVar.b.c(cyoVar, i, objS);
                    }
                }
            }
            i++;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        th.getClass();
        ((ihn) this.c).b(th);
    }

    @Override // com.mapbox.maps.IndoorManager.OnIndoorUpdatedCallback
    public void onOnIndoorUpdated(IndoorState indoorState) {
        indoorState.getClass();
        yjg yjgVar = (yjg) this.c;
        if (yjgVar.e.b) {
            List<IndoorFloor> floors = indoorState.getFloors();
            String selectedFloorId = indoorState.getSelectedFloorId();
            floors.getClass();
            yjgVar.g = floors;
            yjgVar.h = selectedFloorId;
            ckg ckgVar = yjgVar.c;
            if (ckgVar == null) {
                Intrinsics.l("indoorSelectorView");
                throw null;
            }
            ckgVar.c(selectedFloorId, floors);
            yjgVar.a();
        }
    }

    @Override // defpackage.t8
    public boolean p(View view) {
        euw euwVar = (euw) this.c;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) euwVar.f;
        if (viewPager2.s) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.hoi
    public void q(int i, int i2) {
        Log.d("PagedGroupItem", "onMoved. fromPosition: " + i + " toPosition: " + i2);
        cyo cyoVar = (cyo) this.c;
        ArrayList arrayList = cyoVar.d;
        skd skdVar = cyoVar.i;
        Log.d("PagedGroupItem", "last valid index: " + (cyoVar.n() + (-1)));
        if (i >= cyoVar.n()) {
            skdVar.A(new fyo(d6e.l("Attempt to move group from out of bounds index ", i, cyoVar.n(), ", groupCount: ")));
            return;
        }
        if (i2 >= cyoVar.n()) {
            skdVar.A(new fyo(d6e.l("Attempt to move group to out of bounds index ", i2, cyoVar.n(), ", groupCount: ")));
            return;
        }
        t7f t7fVarM = cyoVar.m(i);
        t7fVarM.getClass();
        t7fVarM.i(cyoVar);
        int iQ = cyoVar.q(t7fVarM);
        arrayList.remove(t7fVarM);
        cyoVar.b.g(cyoVar, iQ, t7fVarM.a());
        cyoVar.t();
        t7fVarM.g(cyoVar);
        arrayList.add(i2, t7fVarM);
        cyoVar.s(yg8.G(arrayList.subList(0, i2)) + cyoVar.p(), t7fVarM.a());
        cyoVar.t();
    }

    @Override // defpackage.c1g
    public String r() {
        return null;
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        ((lbq) obj).getClass();
        return null;
    }

    @Override // defpackage.c1g
    public void setJavaScriptPatchNumber(String str) {
        ((t4w) ((aih) this.c)).b(new nln(str, (byte) 12));
    }

    @Override // defpackage.c1g
    public String t() {
        return ((t4w) ((aih) this.c)).e("io.embrace.reactnative.version");
    }

    @Override // defpackage.iw3
    public void u(wv3 wv3Var, Throwable th) {
        d74 d74Var = (d74) this.c;
        ect ectVar = gct.c;
        d74Var.resumeWith(new fct(th));
    }

    @Override // defpackage.c1g
    public String v() {
        return ((t4w) ((aih) this.c)).e("io.embrace.reactnative.sdk.version");
    }

    @Override // defpackage.c1g
    public void w(String str) {
        ((t4w) ((aih) this.c)).b(new nln(str, (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable x(mb20 mb20Var, yk6 yk6Var) {
        q1j q1jVar;
        if (yk6Var instanceof q1j) {
            q1jVar = (q1j) yk6Var;
            int i = q1jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                q1jVar.j = i - Level.ALL_INT;
            } else {
                q1jVar = new q1j(this, yk6Var);
            }
        } else {
            q1jVar = new q1j(this, yk6Var);
        }
        Object objB = q1jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q1jVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            ServiceUsersV4 serviceUsersV4 = (ServiceUsersV4) this.c;
            q1jVar.j = 1;
            objB = serviceUsersV4.b(mb20Var, q1jVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        List<vna> list = ((sna) objB).a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (vna vnaVar : list) {
            vnaVar.getClass();
            fy10 fy10Var = new fy10();
            fy10Var.setRemoteId(vnaVar.a);
            fy10Var.setName(vnaVar.b);
            fy10Var.setDescription(vnaVar.c);
            fy10Var.setOrder(vnaVar.d);
            String str = vnaVar.e;
            fy10Var.setType(str != null ? fy10.b.Companion.fromSystemName(str) : null);
            String str2 = vnaVar.f;
            fy10Var.setPrivacyLevel(str2 != null ? l7r.b(str2) : null);
            fy10Var.setOwnerId(vnaVar.g);
            fy10Var.setUserId(vnaVar.h);
            fy10Var.setCollaborative(vnaVar.i);
            pna pnaVar = vnaVar.j;
            fy10Var.setMetadata(new i2l(pnaVar != null ? pnaVar.a : null, pnaVar != null ? pnaVar.b : null, null, pnaVar != null ? pnaVar.c : null, pnaVar != null ? pnaVar.d : null, 4, null));
            arrayList.add(fy10Var);
        }
        return arrayList;
    }

    public void y() {
        dsm dsmVar = (dsm) this.c;
        dsmVar.h.B6(cyl.b);
        dsmVar.g.a.g(new nak(false));
    }

    public void z(Shader shader) {
        this.c = shader;
    }

    @Override // defpackage.hu5
    public void e0() {
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    public yuf(aih aihVar) {
        this.b = (byte) 14;
        aihVar.getClass();
        this.c = aihVar;
    }

    public yuf(skd skdVar) {
        this.b = (byte) 4;
        skdVar.getClass();
        this.c = skdVar;
    }

    @Override // defpackage.c1g
    public void j(String str) {
    }

    public yuf(j6b j6bVar) {
        this.b = (byte) 15;
        j6bVar.getClass();
        this.c = j6bVar;
    }

    public yuf(hat hatVar) {
        this.b = (byte) 6;
        hatVar.getClass();
        this.c = hatVar;
    }

    public yuf(u8h u8hVar) {
        this.b = (byte) 7;
        u8hVar.getClass();
        this.c = u8hVar;
    }

    public yuf(uz4 uz4Var) {
        this.b = (byte) 0;
        uz4Var.getClass();
        this.c = uz4Var;
    }

    public yuf(le10 le10Var) {
        this.b = (byte) 28;
        le10Var.getClass();
        this.c = le10Var;
    }

    public /* synthetic */ yuf(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
