package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.db.database.user.UserDatabase;
import defpackage.c1r;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class md9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md9(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new md9((uhl) this.i, (pd9) obj3, (SnapshotStateList) obj2, continuation, (byte) 0);
            case 1:
                md9 md9Var = new md9((els) obj3, (d3s) obj2, continuation);
                md9Var.i = ((sh4) obj).a;
                return md9Var;
            case 2:
                md9 md9Var2 = new md9((rt60) obj3, continuation, (rt60) obj2);
                md9Var2.i = obj;
                return md9Var2;
            default:
                return new md9((File) this.i, (e1r) obj3, (j0b) obj2, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((md9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Object obj3 = ((sh4) obj).a;
                md9 md9Var = new md9((els) this.j, (d3s) this.k, (Continuation) obj2);
                md9Var.i = obj3;
                return md9Var.invokeSuspend(Unit.a);
            case 2:
                return ((md9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((md9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [fct] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        ?? fctVar;
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pd9 pd9Var = (pd9) obj3;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                for (nml nmlVar : (Set) ((uhl) this.i).getValue()) {
                    if (!((List) pd9Var.b().e.b.getValue()).contains(nmlVar) && !snapshotStateList.contains(nmlVar)) {
                        pd9Var.b().b(nmlVar);
                    }
                }
                return Unit.a;
            case 1:
                Object obj4 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                els elsVar = (els) obj3;
                boolean z = obj4 instanceof rh4;
                if (!z) {
                    elsVar.b = obj4;
                }
                d3s d3sVar = (d3s) obj2;
                if (z) {
                    Throwable thA = sh4.a(obj4);
                    if (thA != null) {
                        throw thA;
                    }
                    d3sVar.a(new ChildCancelledException());
                    elsVar.b = o41.e;
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar = gct.c;
                    List list = (List) khg.x0(((UserDatabase) ((rt60) obj2).b).A().a, true, false, new ij((byte) 11));
                    fctVar = new HashSet(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        fctVar.add(new h0t(((ye3) it.next()).b()));
                    }
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                rt60 rt60Var = (rt60) obj3;
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.k(((ofy) rt60Var.d).a(), "LocalDbUserBlocklistManager", "Problem running local DB blocklist call", thB, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    return null;
                }
                return fctVar;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File file = (File) this.i;
                new s5d((byte) 2);
                gvp gvpVar = new gvp("PreloadManager", "Obtaining file:qazaqtour_ship_at_settings");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                File file2 = new File(file, "qazaqtour_ship_at_settings");
                if (!file2.exists()) {
                    try {
                        InputStream inputStreamOpenRawResource = ((e1r) obj3).a.getResources().openRawResource(R.raw.qazaqtour_ship_at_settings);
                        inputStreamOpenRawResource.getClass();
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        a930.x(inputStreamOpenRawResource, fileOutputStream);
                        fileOutputStream.close();
                        ((ykg) lgjVar.o()).g(gvpVar, new ruw("Extracted file from assets: qazaqtour_ship_at_settings", gvpVar.asSpanRoot()), hvw.a("Extracted file from assets: qazaqtour_ship_at_settings"));
                    } catch (Exception e) {
                        y.b("PreloadManager", "Error extracting file from assets: qazaqtour_ship_at_settings", e);
                        final c1r c1rVar = c1r.UnableToUnzip;
                        throw new Exception(c1rVar, e) { // from class: com.qazaqtour.qazaqtour.util.PreloadManager$PreloadException
                            public final c1r b;
                            public final Throwable c;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("Failed to build preload");
                                c1rVar.getClass();
                                this.b = c1rVar;
                                this.c = e;
                            }

                            @Override // java.lang.Throwable
                            public final String toString() {
                                String string = super.toString();
                                Throwable th2 = this.c;
                                return string + "Preload Error Type: " + this.b + "\n" + (th2 != null ? th2.toString() : null);
                            }
                        };
                    }
                    break;
                }
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                return file2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md9(els elsVar, d3s d3sVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.j = elsVar;
        this.k = d3sVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md9(rt60 rt60Var, Continuation continuation, rt60 rt60Var2) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = rt60Var;
        this.k = rt60Var2;
    }
}
