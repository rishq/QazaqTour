package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.ColorTheme;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n65 implements add {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public n65(add addVar, boolean z, r65 r65Var) {
        this.d = addVar;
        this.c = z;
        this.e = r65Var;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x016c  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        m65 m65Var;
        byte b = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                r65 r65Var = (r65) obj2;
                if (continuation instanceof m65) {
                    m65Var = (m65) continuation;
                    int i = m65Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        m65Var.i = i - Level.ALL_INT;
                    } else {
                        m65Var = new m65(this, continuation);
                    }
                } else {
                    m65Var = new m65(this, continuation);
                }
                m65 m65Var2 = m65Var;
                Object obj4 = m65Var2.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = m65Var2.i;
                if (i2 == 0) {
                    hzg.W(obj4);
                    add addVar = (add) obj3;
                    Pair pair = (Pair) obj;
                    y75 y75Var = (y75) pair.b;
                    jmc jmcVar = (jmc) pair.c;
                    o920 o920Var = new o920(z, y75Var.b, y75Var.c);
                    jmcVar.getClass();
                    p0p p0pVarB0 = bti.b0(y75Var.a, new q65(r65Var, y75Var, jmcVar, o920Var, new ft4(1, r65Var.b, a64.class, "invoke", "invoke(Lcom/alltrails/model/AlltrailsMap;)Z", 0, (byte) 4), null, (byte) 0));
                    m65Var2.i = 1;
                    if (addVar.emit(p0pVarB0, m65Var2) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 1:
                pog pogVar = (pog) obj3;
                tfg tfgVar = ((prg) obj2).d;
                List list = tfgVar.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : (List) obj) {
                    int iIntValue = ((Number) obj5).intValue();
                    if (z) {
                        if (iIntValue != 0) {
                            int size = list.size();
                            int i3 = iIntValue - 1;
                            if (i3 < 0 || i3 >= size) {
                            }
                        }
                        arrayList.add(obj5);
                    } else if (iIntValue >= 0 && iIntValue < list.size()) {
                        arrayList.add(obj5);
                    }
                }
                Set setQ0 = CollectionsKt.Q0(arrayList);
                uqg uqgVar = (uqg) pogVar;
                uqgVar.getClass();
                setQ0.getClass();
                ps00 ps00Var = uqgVar.r;
                LinkedHashMap linkedHashMap = (LinkedHashMap) ps00Var.i;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) ps00Var.f;
                ps00Var.a = z;
                u52 u52VarT0 = CollectionsKt.T0(tfgVar);
                int iA = rjk.a(jz4.q(10, u52VarT0));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
                Iterator it = u52VarT0.iterator();
                while (true) {
                    s3 s3Var = (s3) it;
                    if (!((Iterator) s3Var.d).hasNext()) {
                        ps00Var.j = linkedHashMap3;
                        Set setF = nuv.f((Set) ps00Var.h, setQ0);
                        Set setF2 = nuv.f(setQ0, (Set) ps00Var.h);
                        ((duy) ((g4y) ps00Var.d)).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Iterator it2 = setF.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            Long l = (Long) linkedHashMap2.remove(Integer.valueOf(iIntValue2));
                            if (l != null) {
                                linkedHashMap.put(Integer.valueOf(iIntValue2), Long.valueOf(((Number) linkedHashMap.getOrDefault(Integer.valueOf(iIntValue2), 0L)).longValue() + (jCurrentTimeMillis - l.longValue())));
                            }
                        }
                        Iterator it3 = setF2.iterator();
                        while (it3.hasNext()) {
                            linkedHashMap2.put(Integer.valueOf(((Number) it3.next()).intValue()), Long.valueOf(jCurrentTimeMillis));
                        }
                        ps00Var.h = setQ0;
                        return Unit.a;
                    }
                    IndexedValue indexedValue = (IndexedValue) s3Var.next();
                    int i4 = indexedValue.a;
                    nqg nqgVar = (nqg) indexedValue.b;
                    if (z) {
                        i4++;
                    }
                    linkedHashMap3.put(Integer.valueOf(i4), nqgVar);
                }
                break;
            default:
                MapboxMap mapboxMap = ((ack) obj3).c;
                if (z) {
                    mapboxMap.setInitialStyleColorTheme();
                } else {
                    mapboxMap.setStyleColorTheme((ColorTheme) obj2);
                }
                return Unit.a;
        }
    }

    public n65(pog pogVar, prg prgVar, boolean z) {
        this.d = pogVar;
        this.e = prgVar;
        this.c = z;
    }

    public n65(boolean z, ack ackVar, ColorTheme colorTheme) {
        this.c = z;
        this.d = ackVar;
        this.e = colorTheme;
    }
}
