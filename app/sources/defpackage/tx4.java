package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.qazaqtour.guides.ui.GuideScreenKey;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tx4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ tx4(fqw fqwVar, List list, bls blsVar, bls blsVar2, to6 to6Var, wiw wiwVar, Function0 function0) {
        this.b = (byte) 8;
        this.e = fqwVar;
        this.f = list;
        this.c = blsVar;
        this.d = blsVar2;
        this.h = to6Var;
        this.i = wiwVar;
        this.g = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Function1 function1;
        rud rudVar;
        rud rudVar2;
        r9f r9fVar;
        q9f q9fVar;
        float f;
        byte b = this.b;
        String str2 = "";
        byte b2 = 12;
        Object[] objArr = 0;
        byte b3 = 3;
        final byte b4 = 1;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        switch (b) {
            case 0:
                pw4 pw4Var = (pw4) obj8;
                tfg tfgVar = (tfg) obj7;
                Function0 function0 = (Function0) obj6;
                Function1 function2 = (Function1) obj5;
                Function1 function3 = (Function1) obj4;
                Function1 function4 = (Function1) obj3;
                Function1 function5 = (Function1) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                if (pw4Var == pw4.ViewCollaborators) {
                    m0i.e(m0iVar, null, null, new gh5(true, 1880265437, new kn(function0, (byte) 2)), 3);
                }
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    m0i.e(m0iVar, null, null, new gh5(true, -2043682689, new dl4(it.next(), (Object) function2, (Object) function3, (Object) pw4Var, (Object) function4, (Object) function5, (byte) 2)), 3);
                    arrayList.add(Unit.a);
                }
                return Unit.a;
            case 1:
                v8f v8fVar = (v8f) obj8;
                r9f r9fVar2 = (r9f) obj7;
                final SnapshotStateList snapshotStateList = (SnapshotStateList) obj6;
                final Function1 function6 = (Function1) obj5;
                Function1 function7 = (Function1) obj4;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, null, null, new gh5(true, 1384253196, new pk((e1i) obj3, r9fVar2, v8fVar, (byte) 21)), 3);
                q9f q9fVar2 = (q9f) ((uhl) obj2).getValue();
                int i = 0;
                int i2 = 1;
                Class<v8f> cls = v8f.class;
                rud rudVar3 = new rud(i2, v8fVar, cls, "onSaveClick", "onSaveClick(J)V", i, (byte) 24);
                rud rudVar4 = new rud(i2, v8fVar, cls, "onGalleryClick", "onGalleryClick(Lcom/qazaqtour/guides/domain/GuideTrail;)V", i, (byte) 25);
                byte b5 = 26;
                rud rudVar5 = new rud(i2, v8fVar, cls, "onTrailDetailsClick", "onTrailDetailsClick(J)V", i, b5);
                jv1 jv1Var = new jv1(2, v8fVar, cls, "onDownloadClicked", "onDownloadClicked(JJ)V", i, b5);
                rud rudVar6 = new rud(1, v8fVar, cls, "onStaticMapClick", "onStaticMapClick(J)V", i, (byte) 27);
                q31 q31Var = new q31(3, v8fVar, v8f.class, "onRecommendedGuideClick", "onRecommendedGuideClick(JILjava/lang/String;)V", 0, (byte) 4);
                q2e q2eVar = new q2e(0, v8fVar, cls, "onViewAllGuidesClicked", "onViewAllGuidesClicked()V", i, (byte) 12);
                jv1 jv1Var2 = new jv1(2, v8fVar, cls, "onRecommendedGuideViewed", "onRecommendedGuideViewed(JI)V", i, (byte) 27);
                snapshotStateList.getClass();
                function6.getClass();
                function7.getClass();
                List<bcf> list = r9fVar2.a;
                List list2 = r9fVar2.d;
                for (bcf bcfVar : list) {
                    if (bcfVar != null) {
                        byte b6 = 27;
                        if (bcfVar instanceof vbf) {
                            str = str2;
                            m0i.e(m0iVar2, GuideScreenKey.Cover.b, null, new gh5(true, 470323436, new uu1(bcfVar, b6)), 2);
                        } else {
                            str = str2;
                            if (bcfVar instanceof wbf) {
                                m0i.e(m0iVar2, GuideScreenKey.Main.b, null, new gh5(true, 1711140195, new pk(bcfVar, r9fVar2, function7, false, (byte) 22)), 2);
                            } else {
                                Function1 function8 = function7;
                                if (bcfVar instanceof ubf) {
                                    ubf ubfVar = (ubf) bcfVar;
                                    int i3 = ubfVar.a;
                                    zbf zbfVar = ubfVar.b;
                                    List<di6> listB0 = CollectionsKt.B0(ubfVar.c, new ms7(b6));
                                    ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
                                    for (di6 di6Var : listB0) {
                                        int i4 = k9f.a;
                                        di6Var.getClass();
                                        int i5 = i3;
                                        String str3 = di6Var.a;
                                        q9f q9fVar3 = q9fVar2;
                                        String str4 = di6Var.b;
                                        rud rudVar7 = rudVar4;
                                        String str5 = di6Var.c;
                                        if (str5 == null) {
                                            str5 = str;
                                        }
                                        arrayList2.add(new i9f(str3, str4, k9f.a(di6Var.d), str5));
                                        q9fVar2 = q9fVar3;
                                        rudVar4 = rudVar7;
                                        i3 = i5;
                                    }
                                    final int i6 = i3;
                                    q9f q9fVar4 = q9fVar2;
                                    rud rudVar8 = rudVar4;
                                    tfg tfgVarC0 = isg.c0(arrayList2);
                                    p9f p9fVar = new p9f(zbfVar, tfgVarC0);
                                    o05 o05Var = new o05(r9fVar2.b.b);
                                    int i7 = m9f.a;
                                    Iterator it2 = tfgVarC0.b.iterator();
                                    final int i8 = 0;
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        final i9f i9fVar = (i9f) next;
                                        final p9f p9fVar2 = p9fVar;
                                        final o05 o05Var2 = o05Var;
                                        final Function1 function9 = function8;
                                        final q9f q9fVar5 = q9fVar4;
                                        m0i.e(m0iVar2, new GuideScreenKey.Content(i9, i9fVar.b), null, new gh5(true, -1359557760, new y3e() { // from class: l9f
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
                                            @Override // defpackage.y3e
                                            public final Object invoke(Object obj9, Object obj10, Object obj11) {
                                                rk5 rk5Var = (rk5) obj10;
                                                int iIntValue = ((Integer) obj11).intValue();
                                                ((exh) obj9).getClass();
                                                wce wceVar = (wce) rk5Var;
                                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                    int i10 = i6;
                                                    boolean zF = wceVar.f(i10);
                                                    int i11 = i8;
                                                    boolean zF2 = zF | wceVar.f(i11);
                                                    Object objO0 = wceVar.o0();
                                                    pk5 pk5Var = qk5.a;
                                                    if (zF2 || objO0 == pk5Var) {
                                                        objO0 = new q9f(i10, i11);
                                                        wceVar.R0(objO0);
                                                    }
                                                    q9f q9fVar6 = (q9f) objO0;
                                                    q9f q9fVar7 = q9fVar5;
                                                    uhl uhlVarN0 = al6.N0(q9fVar7, wceVar);
                                                    boolean zH = wceVar.h(Integer.valueOf(i10)) | wceVar.h(Integer.valueOf(i11));
                                                    Object objO1 = wceVar.o0();
                                                    i9f i9fVar2 = i9fVar;
                                                    Function1 function10 = function9;
                                                    if (zH || objO1 == pk5Var) {
                                                        objO1 = new buk(q9fVar6, i9fVar2, i11, function10, function6, uhlVarN0);
                                                        wceVar.R0(objO1);
                                                    }
                                                    Function0 function11 = (Function0) objO1;
                                                    boolean zF3 = Intrinsics.f(q9fVar7, q9fVar6);
                                                    long jC = o05Var2.c(wceVar);
                                                    boolean zH2 = wceVar.h(function10);
                                                    p9f p9fVar3 = p9fVar2;
                                                    boolean zH3 = zH2 | wceVar.h(p9fVar3) | wceVar.f(i11) | wceVar.h(i9fVar2);
                                                    Object objO2 = wceVar.o0();
                                                    if (zH3 || objO2 == pk5Var) {
                                                        ur urVar = new ur((Object) function10, (Object) p9fVar3, i11, (Object) i9fVar2, (byte) 3);
                                                        i9fVar2 = i9fVar2;
                                                        wceVar.R0(urVar);
                                                        objO2 = urVar;
                                                    }
                                                    z0v.o(i9fVar2, zF3, jC, function11, (Function1) objO2, wceVar, 0);
                                                } else {
                                                    wceVar.w0();
                                                }
                                                return Unit.a;
                                            }
                                        }), 2);
                                        it2 = it2;
                                        q9fVar4 = q9fVar5;
                                        i8 = i9;
                                        function8 = function9;
                                        o05Var = o05Var2;
                                        p9fVar = p9fVar2;
                                        function6 = function6;
                                    }
                                    function1 = function6;
                                    q9fVar = q9fVar4;
                                    rudVar = rudVar8;
                                    rudVar2 = rudVar3;
                                    r9fVar = r9fVar2;
                                    function7 = function8;
                                } else {
                                    rud rudVar9 = rudVar4;
                                    function7 = function8;
                                    function1 = function6;
                                    q9f q9fVar6 = q9fVar2;
                                    if (bcfVar instanceof acf) {
                                        m0i.e(m0iVar2, null, null, psg.d, 3);
                                        Iterator it3 = list2.iterator();
                                        int i10 = 0;
                                        while (it3.hasNext()) {
                                            Object next2 = it3.next();
                                            int i11 = i10 + 1;
                                            if (i10 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            final scf scfVar = (scf) next2;
                                            Iterator it4 = it3;
                                            q9f q9fVar7 = q9fVar6;
                                            GuideScreenKey.Trail trail = new GuideScreenKey.Trail(i11, scfVar.a.j);
                                            final int size = list2.size();
                                            final boolean z = r9fVar2.e;
                                            r9f r9fVar3 = r9fVar2;
                                            final mbf mbfVar = new mbf(rudVar3, function7, i10, (byte) 0);
                                            rud rudVar10 = rudVar9;
                                            int i12 = i10;
                                            final nbf nbfVar = new nbf((Object) scfVar, (Object) rudVar10, (Object) function7, i12, (byte) 0);
                                            final mbf mbfVar2 = new mbf(rudVar5, function7, i10, (byte) 1);
                                            final nbf nbfVar2 = new nbf((Object) scfVar, (Object) jv1Var, (Object) function7, i12, (byte) 1);
                                            final mbf mbfVar3 = new mbf(rudVar6, function7, i10, (byte) 2);
                                            final uxd uxdVar = new uxd((Object) bcfVar, (Object) function7, (byte) 8);
                                            m0i.e(m0iVar2, trail, null, new gh5(true, 1959613377, new y3e() { // from class: obf
                                                @Override // defpackage.y3e
                                                public final Object invoke(Object obj9, Object obj10, Object obj11) {
                                                    rk5 rk5Var = (rk5) obj10;
                                                    int iIntValue = ((Integer) obj11).intValue();
                                                    ((exh) obj9).getClass();
                                                    wce wceVar = (wce) rk5Var;
                                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        e250.q(scfVar, size, snapshotStateList, mbfVar2, nbfVar2, mbfVar, mbfVar3, nbfVar, z, uxdVar, null, wceVar, 0);
                                                    } else {
                                                        wceVar.w0();
                                                    }
                                                    return Unit.a;
                                                }
                                            }), 2);
                                            it3 = it4;
                                            i10 = i11;
                                            rudVar9 = rudVar10;
                                            q9fVar6 = q9fVar7;
                                            r9fVar2 = r9fVar3;
                                            rudVar3 = rudVar3;
                                        }
                                        rudVar = rudVar9;
                                        rudVar2 = rudVar3;
                                        r9fVar = r9fVar2;
                                        q9fVar = q9fVar6;
                                    } else {
                                        rudVar = rudVar9;
                                        rudVar2 = rudVar3;
                                        r9fVar = r9fVar2;
                                        q9fVar = q9fVar6;
                                        if (bcfVar instanceof xbf) {
                                            m0i.e(m0iVar2, GuideScreenKey.Recommendations.b, null, new gh5(true, 671787833, new l9(new gh5(true, -1313247926, new kk7((Object) bcfVar, (Object) q31Var, (Object) q2eVar, (Object) jv1Var2, (byte) 26)), (byte) 7)), 2);
                                        }
                                    }
                                }
                            }
                            rudVar4 = rudVar;
                            str2 = str;
                            function6 = function1;
                            q9fVar2 = q9fVar;
                            r9fVar2 = r9fVar;
                            rudVar3 = rudVar2;
                        }
                        rudVar2 = rudVar3;
                        r9fVar = r9fVar2;
                        q9fVar = q9fVar2;
                        rudVar = rudVar4;
                        function1 = function6;
                        rudVar4 = rudVar;
                        str2 = str;
                        function6 = function1;
                        q9fVar2 = q9fVar;
                        r9fVar2 = r9fVar;
                        rudVar3 = rudVar2;
                    }
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 2:
                lnh lnhVar = (lnh) obj8;
                final Function0 function10 = (Function0) obj6;
                final Function0 function11 = (Function0) obj7;
                Function0 function12 = (Function0) obj5;
                Function2 function13 = (Function2) obj4;
                c4e c4eVar = (c4e) obj3;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                m0i.e(m0iVar3, "guides_landing_header", null, doj.e, 2);
                m0i.e(m0iVar3, null, null, new gh5(true, 1755923921, new pk(lnhVar, (Function0) obj2, c4eVar, (byte) 25)), 3);
                if (lnhVar instanceof knh) {
                    final dgf dgfVar = (dgf) ((knh) lnhVar).a;
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    m0i.e(m0iVar3, null, null, new gh5(true, -1915220799, new y3e() { // from class: sef
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj9, Object obj10, Object obj11) {
                            byte b7 = objArr2;
                            Function0 function14 = function10;
                            dgf dgfVar2 = dgfVar;
                            exh exhVar = (exh) obj9;
                            rk5 rk5Var = (rk5) obj10;
                            int iIntValue = ((Integer) obj11).intValue();
                            switch (b7) {
                                case 0:
                                    exhVar.getClass();
                                    wce wceVar = (wce) rk5Var;
                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 80.0f, 0.0f, 0.0f, 13);
                                        cgf cgfVarB = dgfVar2.b();
                                        String str6 = cgfVarB != null ? cgfVarB.b : null;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        wv7.p(6, wceVar, o7lVarJ0, str6, function14);
                                    } else {
                                        wceVar.w0();
                                    }
                                    break;
                                default:
                                    exhVar.getClass();
                                    wce wceVar2 = (wce) rk5Var;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        cgf cgfVarB2 = dgfVar2.b();
                                        Integer numValueOf = cgfVarB2 != null ? Integer.valueOf(cgfVarB2.c) : null;
                                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                                        cgf cgfVarB3 = dgfVar2.b();
                                        Integer numValueOf2 = cgfVarB3 != null ? Integer.valueOf(cgfVarB3.d) : null;
                                        wv7.o(iIntValue2, numValueOf2 != null ? numValueOf2.intValue() : 0, 0, wceVar2, function14);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), 3);
                    m0i.e(m0iVar3, "guides_landing_location_header", null, new gh5(true, -367057160, new y3e() { // from class: sef
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj9, Object obj10, Object obj11) {
                            byte b7 = b4;
                            Function0 function14 = function11;
                            dgf dgfVar2 = dgfVar;
                            exh exhVar = (exh) obj9;
                            rk5 rk5Var = (rk5) obj10;
                            int iIntValue = ((Integer) obj11).intValue();
                            switch (b7) {
                                case 0:
                                    exhVar.getClass();
                                    wce wceVar = (wce) rk5Var;
                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 80.0f, 0.0f, 0.0f, 13);
                                        cgf cgfVarB = dgfVar2.b();
                                        String str6 = cgfVarB != null ? cgfVarB.b : null;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        wv7.p(6, wceVar, o7lVarJ0, str6, function14);
                                    } else {
                                        wceVar.w0();
                                    }
                                    break;
                                default:
                                    exhVar.getClass();
                                    wce wceVar2 = (wce) rk5Var;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        cgf cgfVarB2 = dgfVar2.b();
                                        Integer numValueOf = cgfVarB2 != null ? Integer.valueOf(cgfVarB2.c) : null;
                                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                                        cgf cgfVarB3 = dgfVar2.b();
                                        Integer numValueOf2 = cgfVarB3 != null ? Integer.valueOf(cgfVarB3.d) : null;
                                        wv7.o(iIntValue2, numValueOf2 != null ? numValueOf2.intValue() : 0, 0, wceVar2, function14);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), 2);
                    bgf bgfVar = dgfVar.c;
                    bgfVar.getClass();
                    function13.getClass();
                    function12.getClass();
                    c4eVar.getClass();
                    if (bgfVar instanceof xff) {
                        m0i.g(m0iVar3, 10, null, coj.c, 6);
                    } else if (bgfVar instanceof wff) {
                        m0i.e(m0iVar3, null, null, new gh5(true, -1357626620, new kn(function12, b2)), 3);
                    } else {
                        if (!(bgfVar instanceof agf)) {
                            k530.a();
                            return null;
                        }
                        tfg tfgVar2 = ((agf) bgfVar).a;
                        m0iVar3.f(tfgVar2.b.size(), new z5(new iqc((byte) 23), tfgVar2, HttpConstants.CR), new sk(tfgVar2, (byte) 15), new gh5(true, 2039820996, new fe8(tfgVar2, function13, c4eVar, b3)));
                    }
                }
                return Unit.a;
            case 3:
                Function1 function14 = (Function1) obj5;
                Function1 function15 = (Function1) obj4;
                Function0 function16 = (Function0) obj6;
                Function0 function17 = (Function0) obj7;
                Function0 function18 = (Function0) obj2;
                Function1 function19 = (Function1) obj3;
                m0i m0iVar4 = (m0i) obj;
                m0iVar4.getClass();
                for (Map.Entry entry : ((b3k) obj8).i.b.entrySet()) {
                    m0i.e(m0iVar4, null, null, new gh5(true, 1324075648, new kqf((r2k) entry.getKey(), function14, function15, function16, function17, function18, function19, (ith) entry.getValue())), 3);
                }
                return Unit.a;
            case 4:
                tgl tglVar = (tgl) obj8;
                qj5 qj5Var = (qj5) obj7;
                Function1 function20 = (Function1) obj5;
                Function1 function21 = (Function1) obj4;
                Function1 function22 = (Function1) obj3;
                uhl uhlVar = (uhl) obj2;
                qc1 qc1Var = (qc1) obj;
                if (!((List) ((w5x) obj6).getValue()).contains(qc1Var.b())) {
                    return new ei6(ipa.b, w1b.b);
                }
                String str6 = ((nml) qc1Var.b()).g;
                int iB = tglVar.b(str6);
                if (iB >= 0) {
                    f = tglVar.c[iB];
                } else {
                    tglVar.f(str6, 0.0f);
                    f = 0.0f;
                }
                if (!((nml) qc1Var.a()).g.equals(((nml) qc1Var.b()).g)) {
                    f = (((Boolean) ((nqw) qj5Var.c).getValue()).booleanValue() || ((Boolean) uhlVar.getValue()).booleanValue()) ? f - 1.0f : f + 1.0f;
                }
                tglVar.f(((nml) qc1Var.a()).g, f);
                return new ei6((ipa) function20.invoke(qc1Var), (w1b) function21.invoke(qc1Var), f, (thw) function22.invoke(qc1Var));
            case 5:
                xsr xsrVar = (xsr) obj8;
                String str7 = (String) obj7;
                vsr vsrVar = (vsr) obj6;
                String str8 = (String) obj5;
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                Integer num = (Integer) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                boolean zIsFcmPiiDataCaptureEnabled = ((zs5) xsrVar.f).k.b.isFcmPiiDataCaptureEnabled();
                return Boolean.valueOf(ufyVar.b(new qwu(num != null ? num.intValue() : 0, zIsFcmPiiDataCaptureEnabled ? str7 : null, vsrVar.getType(), zIsFcmPiiDataCaptureEnabled ? str8 : null, str9 == null ? "" : str9, zIsFcmPiiDataCaptureEnabled ? str10 : null), xsrVar.d.d()));
            case 6:
                fvs fvsVar = (fvs) obj8;
                dol dolVar = (dol) obj4;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                gh5 gh5Var = new gh5(true, 520867142, new bae(fvsVar, (Function0) obj6, (Function2) obj7, dolVar, (Function1) obj5, (Function0) obj3));
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(nus.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                uq50.s(vnlVar, uosVar.b(ous.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1349749565, new nb((Object) dolVar, (Object) fvsVar, obj2, (byte) 19)));
                return Unit.a;
            case 7:
                j4y j4yVar = (j4y) obj8;
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                uq50.t(vnlVar2, "saved/lists", null, null, null, null, null, new gh5(true, 474788228, new fv1((Object) j4yVar, obj7, obj6, obj5, (byte) 14)), 254);
                uq50.t(vnlVar2, "saved/downloaded_maps", null, null, null, null, null, nw4.h, 254);
                uq50.t(vnlVar2, "saved/parks", null, null, null, null, null, nw4.i, 254);
                uq50.t(vnlVar2, "saved/areas", null, null, null, null, null, nw4.j, 254);
                uq50.t(vnlVar2, "saved/downloads", null, null, null, null, null, new gh5(true, -408939062, new nb((Object) j4yVar, obj4, obj3, (byte) 21)), 254);
                uq50.t(vnlVar2, "saved/invites", null, null, null, null, null, new gh5(true, 323236393, new fr((usf) obj2, j4yVar, (byte) 20)), 254);
                return Unit.a;
            case 8:
                to6 to6Var = (to6) obj3;
                wiw wiwVar = (wiw) obj2;
                Function0 function23 = (Function0) obj6;
                float fFloatValue = ((Float) obj).floatValue();
                float fG = ((fqw) obj8).g();
                float fM = rjw.m(fG, (List) obj7, ((bls) obj5).b, ((bls) obj4).b);
                if (fG != fM) {
                    ln1.f0(to6Var, null, null, new ijw(wiwVar, fG, fM, fFloatValue, function23, null), 3);
                } else if (!((Boolean) ((nqw) wiwVar.b).getValue()).booleanValue() && function23 != null) {
                    function23.invoke();
                }
                return Unit.a;
            case 9:
                final m45 m45Var = (m45) obj7;
                final s0k s0kVar = (s0k) obj6;
                final fdk fdkVar = (fdk) obj5;
                final Point point = (Point) obj4;
                olw olwVar = (olw) obj3;
                final cx0 cx0Var = (cx0) obj2;
                Pair pair = (Pair) obj;
                pair.getClass();
                final String str11 = (String) pair.b;
                final t3x t3xVar = (t3x) pair.c;
                if (((Boolean) obj8).booleanValue()) {
                    return o41.S(h.b, new b1w(m45Var, s0kVar, t3xVar, olwVar, fdkVar, str11, point, cx0Var, (Continuation) null));
                }
                return new de5(new wb() { // from class: r3x
                    @Override // defpackage.wb
                    public final void run() {
                        t3x t3xVar2 = t3xVar;
                        boolean z2 = t3xVar2.e;
                        s0k s0kVar2 = s0kVar;
                        m45 m45Var2 = m45Var;
                        if (!z2) {
                            y.c("StartMapDownload", "no eligible downloads for " + s0kVar2, true);
                            ((qdf) m45Var2.g).d(s0kVar2, "ineligible download", t3xVar2.toString(), "StartMapDownload", null);
                            return;
                        }
                        scn scnVar = (scn) m45Var2.c;
                        fdk fdkVar2 = fdkVar;
                        String str12 = fdkVar2.d;
                        b40 b40Var = fdkVar2.a;
                        if (str12 == null) {
                            str12 = "";
                        }
                        ws10 ws10Var = ((s9) m45Var2.i).a.k;
                        ws10Var.getClass();
                        wq10 user = b40Var.getUser();
                        scnVar.d(s0kVar2, str12, str11, point, t3xVar2, pgj.U(b40Var, ws10Var.r(user != null ? user.getRemoteId() : 0L)), cx0Var);
                    }
                }, (byte) 2);
            default:
                String str12 = (String) obj8;
                mf00 mf00Var = (mf00) obj7;
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                ((nqw) cyxVar.e).setValue(new peg(yg8.b0(new qy4((uex) obj6, (uex) obj5, (uex) obj4, (uex) obj3, (uex) obj2, (byte) 2)), null));
                str12.getClass();
                ((nqw) cyxVar.x0).setValue(new s05((Value) new b5c(str12)));
                if (mf00Var != null) {
                    tfg tfgVar3 = mf00Var.b;
                    tfg tfgVar4 = mf00Var.d;
                    List listJ = iz4.j(Double.valueOf(((Number) tfgVar4.b.get(0)).doubleValue() + ((Number) tfgVar3.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar4.b.get(1)).doubleValue() + ((Number) tfgVar3.b.get(1)).doubleValue()));
                    y4c y4cVar = new y4c("case");
                    y4cVar.d(new j900((byte) 11));
                    y4cVar.i(listJ);
                    y4cVar.d(new j900((byte) 12));
                    y4cVar.i(listJ);
                    y4cVar.d(new j900(HttpConstants.CR));
                    y4cVar.i(listJ);
                    y4cVar.i(tfgVar3);
                    Unit unit = Unit.a;
                    ((nqw) cyxVar.I).setValue(new ml9(y4cVar.c()));
                    ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var.c)));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ tx4(b3k b3kVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function0 function4, Function1 function5) {
        this.b = (byte) 3;
        this.e = b3kVar;
        this.c = function1;
        this.d = function2;
        this.g = function0;
        this.f = function3;
        this.i = function4;
        this.h = function5;
    }

    public /* synthetic */ tx4(tgl tglVar, qj5 qj5Var, Function1 function1, Function1 function2, Function1 function3, w5x w5xVar, uhl uhlVar) {
        this.b = (byte) 4;
        this.e = tglVar;
        this.f = qj5Var;
        this.c = function1;
        this.d = function2;
        this.h = function3;
        this.g = w5xVar;
        this.i = uhlVar;
    }

    public /* synthetic */ tx4(fvs fvsVar, Function0 function0, Function2 function2, dol dolVar, Function1 function1, Function0 function3, uhl uhlVar) {
        this.b = (byte) 6;
        this.e = fvsVar;
        this.g = function0;
        this.f = function2;
        this.d = dolVar;
        this.c = function1;
        this.h = function3;
        this.i = uhlVar;
    }

    public /* synthetic */ tx4(lnh lnhVar, Function0 function0, Function0 function1, Function0 function2, Function2 function3, c4e c4eVar, Function0 function4) {
        this.b = (byte) 2;
        this.e = lnhVar;
        this.g = function0;
        this.f = function1;
        this.c = function2;
        this.d = function3;
        this.h = c4eVar;
        this.i = function4;
    }

    public /* synthetic */ tx4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.c = obj4;
        this.d = obj5;
        this.h = obj6;
        this.i = obj7;
    }
}
