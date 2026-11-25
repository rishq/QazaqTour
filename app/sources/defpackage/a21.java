package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a21 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a21(c21 c21Var, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 0;
        this.j = c21Var;
        this.k = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                return new a21((c21) this.j, (Function2) this.k, (Continuation) obj3).invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                a21 a21Var = new a21(this.k, (Continuation) obj3, (byte) 1);
                a21Var.j = (List) obj;
                a21Var.i = zBooleanValue;
                return a21Var.invokeSuspend(Unit.a);
            case 2:
                a21 a21Var2 = new a21(b, (Continuation) obj3);
                a21Var2.j = (ufl) obj;
                a21Var2.k = (ufl) obj2;
                return a21Var2.invokeSuspend(Unit.a);
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                a21 a21Var3 = new a21((yq7) this.k, (Continuation) obj3, b);
                a21Var3.j = (br7) obj;
                a21Var3.i = zBooleanValue2;
                return a21Var3.invokeSuspend(Unit.a);
            case 4:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                a21 a21Var4 = new a21(this.k, (Continuation) obj3, (byte) 4);
                a21Var4.i = zBooleanValue3;
                a21Var4.j = (eek) obj2;
                return a21Var4.invokeSuspend(Unit.a);
            case 5:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                a21 a21Var5 = new a21(this.k, (Continuation) obj3, (byte) 5);
                a21Var5.i = zBooleanValue4;
                a21Var5.j = (i43) obj2;
                return a21Var5.invokeSuspend(Unit.a);
            case 6:
                a21 a21Var6 = new a21(this.i, (Continuation) obj3);
                a21Var6.j = (l2f) obj;
                a21Var6.k = (Pair) obj2;
                return a21Var6.invokeSuspend(Unit.a);
            case 7:
                a21 a21Var7 = new a21(this.k, (Continuation) obj3, (byte) 7);
                a21Var7.j = (add) obj;
                return a21Var7.invokeSuspend(Unit.a);
            case 8:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                a21 a21Var8 = new a21(this.k, (Continuation) obj3, (byte) 8);
                a21Var8.j = (g6v) obj;
                a21Var8.i = zBooleanValue5;
                return a21Var8.invokeSuspend(Unit.a);
            case 9:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                a21 a21Var9 = new a21(this.k, (Continuation) obj3, (byte) 9);
                a21Var9.j = (obe) obj;
                a21Var9.i = zBooleanValue6;
                return a21Var9.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue7 = ((Boolean) obj2).booleanValue();
                a21 a21Var10 = new a21(this.k, (Continuation) obj3, (byte) 10);
                a21Var10.j = (g210) obj;
                a21Var10.i = zBooleanValue7;
                return a21Var10.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d0  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        MapboxMap mapboxMapDeprecated;
        boolean z;
        j2f j2fVar;
        byte b;
        boolean z2 = false;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    b21 b21Var = ((c21) this.j).a;
                    Function2 function2 = (Function2) this.k;
                    this.i = true;
                    if (function2.invoke(b21Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                List list = (List) this.j;
                boolean z4 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z4) {
                    return y9a.b;
                }
                List<a8h> list2 = list;
                vhi vhiVar = (vhi) this.k;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (a8h a8hVar : list2) {
                    fc8 fc8Var = a8hVar.a;
                    List list3 = a8hVar.b;
                    long j = fc8Var.a;
                    String str = fc8Var.b;
                    int size = list3.size();
                    gc8 gc8Var = (gc8) CollectionsKt.firstOrNull(list3);
                    arrayList.add(vhiVar.g(j, str, size, gc8Var != null ? new v30(gc8Var.b) : null, fb20.G(a8hVar.a.g)));
                }
                return arrayList;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ufl uflVar = (ufl) this.j;
                    hzg.W(obj);
                    return uflVar;
                }
                hzg.W(obj);
                ufl uflVar2 = (ufl) this.j;
                ufl uflVar3 = (ufl) this.k;
                this.j = uflVar3;
                this.i = true;
                ((y1x) uflVar2.b.g).a(null);
                return Unit.a == vo6Var3 ? vo6Var3 : uflVar3;
            case 3:
                br7 br7Var = (br7) this.j;
                boolean z6 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (br7Var.d != z6) {
                    e6x e6xVar = ((yq7) this.k).V;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, br7.a((br7) value, null, 0, null, z6, false, 23)));
                }
                return Unit.a;
            case 4:
                boolean z7 = this.i;
                eek eekVar = (eek) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfb tfbVar = (tfb) this.k;
                irj irjVar = (irj) tfbVar.a.d.c.getValue();
                MapView mapView = (MapView) tfbVar.h.invoke();
                if (mapView == null || (mapboxMapDeprecated = mapView.getMapboxMapDeprecated()) == null) {
                    return null;
                }
                rie rieVarK = vbh.k(mapboxMapDeprecated, eekVar);
                qt8 qt8Var = irjVar.d;
                double d = qt8Var != null ? qt8Var.a : 0.0d;
                boolean z8 = ((guj) tfbVar.a.e.c.getValue()).a;
                gf30 gf30Var = irjVar.c;
                return new h5n(rieVarK, d, z7, z8, gf30Var != null ? gf30Var.a : 0.0d);
            case 5:
                boolean z9 = this.i;
                i43 i43Var = (i43) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3c q3cVar = (q3c) this.k;
                int i = q3c.V2;
                return Boolean.valueOf(!z9 || q3cVar.U.p(i43Var, true));
            case 6:
                l2f l2fVar = (l2f) this.j;
                Pair pair = (Pair) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eez eezVar = (eez) pair.b;
                f2f f2fVar = (f2f) pair.c;
                boolean z10 = this.i;
                boolean z11 = l2fVar.b;
                m2f m2fVar = l2fVar.d;
                long j2 = l2fVar.e;
                z2f z2fVar = l2fVar.a;
                eezVar.getClass();
                if (!eezVar.isActivelyRecording() || f2fVar == null) {
                    return new l2f(new z2f(m2f.None, false, null, null, z10), false, 0L, null, 0L, null);
                }
                long j3 = f2fVar.c;
                m2f m2fVar2 = f2fVar.a;
                m2f m2fVar3 = z2fVar.a;
                long j4 = (z11 == eezVar.isActivelyRecording() && m2fVar2 == m2fVar3) ? l2fVar.c : j3;
                boolean z12 = j3 - j4 >= 10000000000L;
                m2f m2fVar4 = m2f.None;
                if (m2fVar2 == m2fVar4) {
                    z = false;
                } else if (!z11 && m2fVar2 == m2f.Acquiring) {
                    z = true;
                } else if (!z12) {
                    z = z2fVar.b;
                } else if (m2fVar2 != m2f.Strong) {
                    z = true;
                } else {
                    z = false;
                }
                if (eezVar != eez.RECORDING || m2fVar2 == m2fVar3) {
                    z = z;
                    j2fVar = new j2f(m2fVar, j2, null);
                } else {
                    int i2 = k2f.a[m2fVar2.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        z = z;
                        j2fVar = new j2f(m2fVar2, j3, new e2f("Recorder_GPS_Alert", sjk.e(new Pair(LinkHeader.Parameters.Type, nie.o(m2fVar2)), new Pair("previously", m2fVar != null ? nie.o(m2fVar) : "none"), new Pair("duration", String.valueOf(m2fVar != null ? (j3 - j2) / 1000000000 : 0L)))));
                    } else if (i2 != 3) {
                        if (i2 != 4 && i2 != 5) {
                            k530.a();
                            return null;
                        }
                        j2fVar = new j2f(m2fVar, j2, null);
                    } else if (m2fVar != null) {
                        j2fVar = new j2f(null, j2, new e2f("Recorder_GPS_Alert_Dismissed", sjk.e(new Pair(LinkHeader.Parameters.Type, nie.o(m2fVar)), new Pair("duration", String.valueOf(m2fVar != null ? (j3 - j2) / 1000000000 : 0L)))));
                    } else {
                        j2fVar = new j2f(null, j2, null);
                    }
                }
                return new l2f(new z2f(f2fVar.a, z, f2fVar.b, Long.valueOf(j3), z10), eezVar.isActivelyRecording() && m2fVar2 != m2fVar4, j4, j2fVar.a, j2fVar.b, j2fVar.c);
            case 7:
                add addVar = (add) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    tfj.h(((vof) this.k).g.a(), "HeroImageCarouselViewModel", "waitForGallerySectionsAvailability: Fetch timeout.", null, null, luv.b(pfj.a), 12);
                    Boolean bool = Boolean.FALSE;
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(bool, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                g6v g6vVar = (g6v) this.j;
                boolean z14 = this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (g6vVar == null) {
                    b = -1;
                } else if (g6vVar instanceof f6v) {
                    b = 0;
                } else if (g6vVar instanceof d6v) {
                    b = 1;
                } else if (g6vVar instanceof c6v) {
                    b = 2;
                } else {
                    b = g6vVar instanceof e6v ? (byte) 3 : (byte) -2;
                }
                if (b == 0) {
                    tfg tfgVar = ((f6v) g6vVar).a;
                    if (tfgVar == null || !tfgVar.b.isEmpty()) {
                        Iterator it = tfgVar.b.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                l7v l7vVar = (l7v) it.next();
                                if (l7vVar instanceof j7v) {
                                    j7v j7vVar = (j7v) l7vVar;
                                    if (j7vVar.b || (j7vVar.a instanceof q3v)) {
                                    }
                                }
                            }
                        }
                        if (z14) {
                            z2 = true;
                        }
                    }
                } else if (b != 1) {
                    if (b != 2 && b != 3) {
                        k530.a();
                        return null;
                    }
                } else if (z14) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 9:
                obe obeVar = (obe) this.j;
                boolean z15 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                bpy bpyVar = new bpy(R.string.gallery_segment_control_sights);
                skp skpVar = (skp) this.k;
                c8e c8eVar = new c8e(skpVar.B6());
                spu spuVar = skpVar.c;
                spuVar.getClass();
                String str2 = (String) spuVar.b.h("photoUrlArg");
                if (str2 != null) {
                    return new pce(obeVar, isg.G(new ibe(bpyVar, "sights_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "Sights", c8eVar, uae.c, str2, false, 64)), 0, 0, !z15, 40);
                }
                k530.f("Photo url is required");
                return null;
            default:
                g210 g210Var = (g210) this.j;
                boolean z16 = this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z16) {
                    return new nx20(false, null, y9a.b);
                }
                Context context = (Context) ((unm) this.k).c;
                g210Var.getClass();
                f210 f210Var = g210Var.a;
                qx20 qx20VarP = f210Var != null ? iyi.P(f210Var, context) : null;
                tfg tfgVar2 = g210Var.b;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
                Iterator it2 = tfgVar2.b.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(iyi.P((z110) it2.next(), context));
                }
                new nx20(true, qx20VarP, arrayList2);
                return new nx20(true, qx20VarP, arrayList2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a21(int i, Continuation continuation) {
        super(i, continuation);
        this.h = (byte) 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a21(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a21(boolean z, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 6;
        this.i = z;
    }
}
