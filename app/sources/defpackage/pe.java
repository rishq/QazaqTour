package defpackage;

import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.braze.models.cards.ICardListener;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.MapboxLogger;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pe implements x3e, qdr, gc9, k42, Expected.Action, ifw, ICardListener, uw3, d72 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pe(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public void a(fwx fwxVar) {
        ((s39) this.c).S(fwxVar);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (MapCollectionResponse) ((z9) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (List) ((z9) obj2).invoke(obj);
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            default:
                DateFormat dateFormat = CalorieInfoFragment.q;
                obj.getClass();
                return (wq10) ((gq3) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (Unit) ((o1) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (List) ((y92) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (List) ((y92) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (String) ((uk) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (njn) ((e43) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (njn) ((lr) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (njn) ((f43) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (String) ((o1) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (njn) ((uk) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (lgw) ((f43) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (String) ((w1) obj2).invoke(obj);
            case 22:
                obj.getClass();
                ((m63) obj2).invoke(obj);
                return Boolean.FALSE;
            case 23:
                obj.getClass();
                ((m63) obj2).invoke(obj);
                return Boolean.FALSE;
            case 24:
                obj.getClass();
                return (File) ((lr) obj2).invoke(obj);
        }
    }

    @Override // defpackage.qdr
    public String b(String str) {
        zxm zxmVar = (zxm) this.c;
        str.getClass();
        return zxmVar.v(str);
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        List<ggz> listO = u8o.O(((ta2) this.c).n.m());
        ArrayList arrayList = new ArrayList(jz4.q(10, listO));
        for (ggz ggzVar : listO) {
            ggz ggzVar2 = new ggz(ggzVar);
            String name = ggzVar.getName();
            name.getClass();
            Locale locale = Locale.getDefault();
            locale.getClass();
            ggzVar2.setName(c.h(name, locale));
            arrayList.add(ggzVar2);
        }
        qewVar.b(arrayList);
    }

    @Override // defpackage.k42
    public int d(int i, huh huhVar) {
        return ((ia3) this.c).a(0, i, huhVar);
    }

    @Override // defpackage.gc9
    public fc9 get() {
        byte b = this.b;
        e91 e91Var = (e91) this.c;
        switch (b) {
            case 4:
                break;
        }
        return e91Var.b.c();
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        w82 w82Var = (w82) this.c;
        w82Var.getClass();
        ((None) obj).getClass();
        MapboxLogger.logD("AtmosphereStateApplier", "Added atmosphere: " + w82Var);
        w82Var.c = true;
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        lpi lpiVar;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ky3 ky3Var = (ky3) obj;
                try {
                    ky3Var.c.execute(new dy3(ky3Var, tw3Var, (byte) 0));
                    return "isRepeatingRequestAvailable";
                } catch (RejectedExecutionException unused) {
                    tw3Var.b(new RuntimeException("Unable to check if repeating request is available. Camera executor shut down."));
                    return "isRepeatingRequestAvailable";
                }
            default:
                n54 n54Var = (n54) obj;
                n54Var.n.i();
                p44 p44Var = n54Var.a;
                synchronized (p44Var.a) {
                    try {
                        boolean zIsEmpty = p44Var.b.isEmpty();
                        ww3 ww3Var = p44Var.d;
                        lpi lpiVar2 = ww3Var;
                        ww3 ww3Var2 = ww3Var;
                        if (zIsEmpty) {
                            if (ww3Var == null) {
                                lpiVar2 = dfg.d;
                            }
                            lpiVar = lpiVar2;
                        } else {
                            if (ww3Var == null) {
                                tw3 tw3Var2 = new tw3();
                                tw3Var2.c = new k8t();
                                ww3 ww3Var3 = new ww3(tw3Var2);
                                tw3Var2.b = ww3Var3;
                                tw3Var2.a = cy3.class;
                                try {
                                    synchronized (p44Var.a) {
                                        p44Var.e = tw3Var2;
                                        break;
                                    }
                                    tw3Var2.a = "CameraRepository-deinit";
                                } catch (Exception e) {
                                    ww3Var3.a(e);
                                }
                                p44Var.d = ww3Var3;
                                ww3Var2 = ww3Var3;
                            }
                            p44Var.c.addAll(p44Var.b.values());
                            for (k34 k34Var : p44Var.b.values()) {
                                k34Var.release().k(new s41(p44Var, k34Var, (byte) 24), pg9.b());
                            }
                            p44Var.b.clear();
                            lpiVar = ww3Var2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                lpiVar.k(new s41(n54Var, tw3Var, (byte) 25), n54Var.d);
                return "CameraX shutdownInternal";
        }
    }

    @Override // defpackage.x3e
    public lpi apply(Object obj) {
        nz3 nz3Var = (nz3) this.c;
        if (Boolean.TRUE.equals((Boolean) obj)) {
            long j = nz3Var.d;
            dif difVar = (dif) nz3Var.f;
            ky3 ky3Var = (ky3) nz3Var.g;
            long j2 = j / 1000000;
            pz3 pz3Var = new pz3(new gz3((byte) 2));
            ky3Var.k(pz3Var);
            s41 s41Var = new s41(ky3Var, pz3Var, (byte) 20);
            dmv dmvVar = ky3Var.c;
            ww3 ww3Var = pz3Var.b;
            ww3Var.c.k(s41Var, dmvVar);
            return dl5.G(new z5e((Object) ww3Var, (Object) difVar, j2, (byte) 0));
        }
        return dfg.d;
    }
}
