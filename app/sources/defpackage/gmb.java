package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.FilterKt;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmb extends lwx implements c4e {
    public /* synthetic */ r3c h;
    public /* synthetic */ d4y i;
    public /* synthetic */ aub j;
    public /* synthetic */ dhb k;
    public final /* synthetic */ i550 l;
    public final /* synthetic */ Context m;
    public final /* synthetic */ ccb n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(i550 i550Var, Context context, ccb ccbVar, Continuation continuation) {
        super(5, continuation);
        this.l = i550Var;
        this.m = context;
        this.n = ccbVar;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Context context = this.m;
        ccb ccbVar = this.n;
        gmb gmbVar = new gmb(this.l, context, ccbVar, (Continuation) obj5);
        gmbVar.h = (r3c) obj;
        gmbVar.i = (d4y) obj2;
        gmbVar.j = (aub) obj3;
        gmbVar.k = (dhb) obj4;
        return gmbVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0329  */
    /* JADX WARN: Code duplicated, block: B:119:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String strC;
        String string;
        nf5 nf5Var;
        llb llbVar;
        String str;
        Uri uri;
        Uri.Builder builderBuildUpon;
        Uri uriBuild;
        ArrayList arrayList;
        gmb gmbVar = this;
        r3c r3cVar = gmbVar.h;
        d4y d4yVar = gmbVar.i;
        aub aubVar = gmbVar.j;
        dhb dhbVar = gmbVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean z2 = aubVar instanceof wtb;
        d4yVar.getClass();
        w6v w6vVar = (w6v) gmbVar.n.invoke();
        r3cVar.getClass();
        dhbVar.getClass();
        w6vVar.getClass();
        if (z2) {
            ArrayList arrayList2 = new ArrayList(3);
            for (int i = 0; i < 3; i++) {
                arrayList2.add(nlb.a);
            }
            return arrayList2;
        }
        i550 i550Var = gmbVar.l;
        boolean zE = ((g0r) i550Var.d).e();
        List list = r3cVar.b;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            Object mlbVar = null;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            yob yobVar = (yob) next;
            int i4 = zlb.a[yobVar.b.ordinal()];
            Context context = gmbVar.m;
            switch (i4) {
                case 1:
                    zE = zE;
                    boolean z3 = true;
                    r3c r3cVar2 = r3cVar;
                    ysb ysbVar = yobVar.d;
                    if (ysbVar != null) {
                        hsb hsbVar = yobVar.t;
                        yrb yrbVar = yobVar.u;
                        Integer numValueOf = Integer.valueOf(R.string.space);
                        m80 m80VarV = zti.V(ysbVar);
                        s60 s60Var = ysbVar.b;
                        z70 z70Var = ysbVar.h;
                        i550Var = i550Var;
                        y60 y60Var = ysbVar.c;
                        r3cVar = r3cVar2;
                        ArrayList arrayListC = jq6.C(m80VarV, context, zE ? q3l.a : ggg.a);
                        List listF0 = arrayListC.size() >= 2 ? CollectionsKt.F0(2, arrayListC) : arrayListC;
                        int i5 = i2;
                        List listQ = arrayListC.size() > 2 ? CollectionsKt.Q(2, arrayListC) : y9a.b;
                        SpannableString spannableStringU = ofj.u(listF0, context, null, new lox(numValueOf, 2), 12);
                        SpannableString spannableStringU2 = ofj.u(listQ, context, null, new lox(numValueOf, 2), 12);
                        tc5 comparableMapIdentifier = j0k.toComparableMapIdentifier(dhbVar.a(y60Var));
                        if (comparableMapIdentifier != null) {
                            if (!hzg.J(comparableMapIdentifier.getMapLocalId()) && !hzg.J(comparableMapIdentifier.getMapRemoteId())) {
                                z3 = false;
                            }
                            z = z3;
                        } else {
                            z = false;
                        }
                        int i6 = z70Var.b;
                        if (i6 > 0) {
                            ydg ydgVar = rdg.a;
                            ri1.a.getClass();
                            strC = c0f.C(y60Var.b, new ydg(250, 250), ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                        } else {
                            strC = null;
                        }
                        k70 k70Var = s60Var.f;
                        if (k70Var == null || (str = k70Var.f) == null) {
                            string = null;
                        } else {
                            if (StringsKt.T(str)) {
                                str = null;
                            }
                            if (str == null || (uri = Uri.parse(str)) == null || (builderBuildUpon = uri.buildUpon()) == null) {
                                string = null;
                            } else {
                                eeg eegVar = eeg.c;
                                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(ContentDisposition.Parameters.Size, "larger_wide");
                                if (builderAppendQueryParameter == null || (uriBuild = builderAppendQueryParameter.build()) == null) {
                                    string = null;
                                } else {
                                    string = uriBuild.toString();
                                }
                            }
                        }
                        if (string == null) {
                            string = "";
                        }
                        y60 y60Var2 = ysbVar.c;
                        String str2 = s60Var.c;
                        k60 k60Var = ysbVar.a;
                        String str3 = k60Var != null ? k60Var.e : null;
                        h70 h70Var = ysbVar.e.a;
                        String strE = fhz.e(context, w6vVar, str3, h70Var.b, h70Var.f);
                        h80 h80Var = ysbVar.i;
                        Integer num = (Integer) yg8.i0(d4yVar.b(y60Var));
                        int iIntValue = num != null ? num.intValue() : 0;
                        nf5 nf5VarO = fhz.o(y60Var, d4yVar);
                        String strM580constructorimpl = odg.m580constructorimpl(string);
                        if (hsbVar != null) {
                            String str4 = hsbVar.a;
                            List list2 = hsbVar.b;
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                Iterator it3 = it2;
                                long jLongValue = ((Number) it2.next()).longValue();
                                ri1.a.getClass();
                                arrayList4.add(new oeg(ri1.a(context), d6e.j(jLongValue, "v3/profile_photos/", "/image"), ieg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                                it2 = it3;
                                nf5VarO = nf5VarO;
                                d4yVar = d4yVar;
                            }
                            d4yVar = d4yVar;
                            nf5Var = nf5VarO;
                            llbVar = new llb(str4, arrayList4);
                        } else {
                            d4yVar = d4yVar;
                            nf5Var = nf5VarO;
                            llbVar = null;
                        }
                        mlbVar = new mlb(i5, y60Var2, comparableMapIdentifier, str2, strE, spannableStringU, spannableStringU2, h80Var, iIntValue, nf5Var, z, strC, strM580constructorimpl, i6, llbVar, yrbVar != null ? new klb(yrbVar.a, yrbVar.b) : null, z70Var.a);
                    } else {
                        d4yVar = d4yVar;
                        i550Var = i550Var;
                        dhbVar = dhbVar;
                        r3cVar = r3cVar2;
                        mlbVar = null;
                    }
                    arrayList = arrayList3;
                    if (mlbVar != null) {
                        arrayList.add(mlbVar);
                    }
                    arrayList3 = arrayList;
                    i2 = i3;
                    zE = zE;
                    i550Var = i550Var;
                    r3cVar = r3cVar;
                    it = it;
                    dhbVar = dhbVar;
                    d4yVar = d4yVar;
                    gmbVar = this;
                    break;
                case 2:
                    vrb vrbVar = yobVar.n;
                    if (vrbVar != null) {
                        k9p k9pVar = (k9p) r3cVar.l.get(new q6p(vrbVar.a));
                        zcp zcpVarF = k9pVar != null ? f9j.F(k9pVar) : null;
                        tbb tbbVar = (tbb) i550Var.c;
                        tbbVar.getClass();
                        long j = vrbVar.a;
                        ri1.a.getClass();
                        oeg oegVar = new oeg(ri1.a(context), d6e.j(j, "areas/", "/profile_photo"), zdg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
                        String str5 = vrbVar.b;
                        int i7 = vrbVar.k;
                        String str6 = vrbVar.m;
                        String str7 = vrbVar.n;
                        String str8 = vrbVar.l;
                        boolean zDoesFilterContainAttributes = FilterKt.doesFilterContainAttributes(((dab) tbbVar).d());
                        trb trbVar = vrbVar.o;
                        mlbVar = new hlb(new v6p(j, oegVar.p, str5, i7, str6, str7, str8, zDoesFilterContainAttributes, t6p.c, zcpVarF, null, trbVar != null && trbVar.d), i2);
                    } else {
                        mlbVar = null;
                    }
                    arrayList = arrayList3;
                    if (mlbVar != null) {
                        arrayList.add(mlbVar);
                    }
                    arrayList3 = arrayList;
                    i2 = i3;
                    zE = zE;
                    i550Var = i550Var;
                    r3cVar = r3cVar;
                    it = it;
                    dhbVar = dhbVar;
                    d4yVar = d4yVar;
                    gmbVar = this;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    zE = zE;
                    arrayList = arrayList3;
                    if (mlbVar != null) {
                        arrayList.add(mlbVar);
                    }
                    arrayList3 = arrayList;
                    i2 = i3;
                    zE = zE;
                    i550Var = i550Var;
                    r3cVar = r3cVar;
                    it = it;
                    dhbVar = dhbVar;
                    d4yVar = d4yVar;
                    gmbVar = this;
                    break;
                default:
                    k530.a();
                    return null;
            }
        }
        return arrayList3;
    }
}
