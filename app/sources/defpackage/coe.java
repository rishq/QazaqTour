package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class coe extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ List i;
    public final /* synthetic */ doe j;
    public final /* synthetic */ pau k;
    public final /* synthetic */ List l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ kbu n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coe(List list, doe doeVar, pau pauVar, List list2, boolean z, kbu kbuVar, Continuation continuation) {
        super(1, continuation);
        this.i = list;
        this.j = doeVar;
        this.k = pauVar;
        this.l = list2;
        this.m = z;
        this.n = kbuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new coe(this.i, this.j, this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((coe) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v2 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        nov novVar;
        String str2;
        String str3;
        ?? r24;
        String str4;
        String str5;
        String str6;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        String str7 = null;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        List<List> list = this.i;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (List<vie> list2 : list) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            for (vie vieVar : list2) {
                arrayList2.add(new vbu(vieVar.b, vieVar.c));
            }
            arrayList.add(arrayList2);
        }
        tov tovVarV = chj.V(this.k);
        List listC = a.c(new ybu(arrayList));
        int i = 0;
        List list3 = this.l;
        if (list3 != null) {
            List<bp6> list4 = list3;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
            int i2 = 0;
            int i3 = 0;
            for (bp6 bp6Var : list4) {
                String str8 = str7;
                vv vvVar = bp6Var.a;
                int i4 = bp6Var.e;
                int i5 = cp6.a[vvVar.ordinal()];
                if (i5 == 1) {
                    i = i4;
                } else if (i5 == 2) {
                    i2 = i4;
                } else {
                    if (i5 != 3) {
                        k530.a();
                        return str8;
                    }
                    i3 = i4;
                }
                arrayList3.add(Unit.a);
                str7 = str8;
            }
            str = str7;
            novVar = new nov(i, i2, i3, SyslogConstants.LOG_CLOCK);
        } else {
            str = null;
            novVar = new nov(i, i, i, ModuleDescriptor.MODULE_VERSION);
        }
        kbu kbuVar = this.n;
        kbuVar.getClass();
        ibu ibuVar = kbuVar.a;
        if (ibuVar != null) {
            int i6 = qbu.a[ibuVar.ordinal()];
            if (i6 == 1) {
                str6 = "scenicViews";
            } else if (i6 == 2) {
                str6 = "popular";
            } else {
                if (i6 != 3) {
                    k530.a();
                    return str;
                }
                str6 = "fewerCrowds";
            }
            str2 = str6;
        } else {
            str2 = str;
        }
        hbu hbuVar = kbuVar.b;
        if (hbuVar != null) {
            int i7 = qbu.b[hbuVar.ordinal()];
            if (i7 == 1) {
                str5 = "more";
            } else {
                if (i7 != 2) {
                    k530.a();
                    return str;
                }
                str5 = "less";
            }
            str3 = str5;
        } else {
            str3 = str;
        }
        Object obj2 = kbuVar.c;
        if (((Collection) obj2).isEmpty()) {
            obj2 = str;
        }
        if (obj2 != null) {
            Iterable<jbu> iterable = (Iterable) obj2;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, iterable));
            for (jbu jbuVar : iterable) {
                jbuVar.getClass();
                int i8 = qbu.c[jbuVar.ordinal()];
                if (i8 == 1) {
                    str4 = ggz.PAVED;
                } else if (i8 == 2) {
                    str4 = "gravel";
                } else {
                    if (i8 != 3) {
                        k530.a();
                        return str;
                    }
                    str4 = "natural";
                }
                arrayList4.add(str4);
            }
            r24 = arrayList4;
        } else {
            r24 = str;
        }
        zbu zbuVar = new zbu(tovVarV, listC, new nov(novVar.a, novVar.b, novVar.c, novVar.d, str2, str3, r24), this.m);
        bov bovVar = this.j.a;
        this.h = true;
        Object objG = bovVar.g(zbuVar, this);
        return objG == vo6Var ? vo6Var : objG;
    }
}
