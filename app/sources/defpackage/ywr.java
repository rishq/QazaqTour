package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ywr implements add {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ywr(add addVar, CoroutineContext coroutineContext) {
        this.b = (byte) 7;
        this.c = coroutineContext;
        this.d = dry.b(coroutineContext);
        this.e = new qs00(addVar, null, (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [nf5] */
    public Object b(Map map, Continuation continuation) {
        wz10 wz10Var;
        Object obj;
        Object obj2;
        Object fctVar;
        b020 b020Var = (b020) this.d;
        if (continuation instanceof wz10) {
            wz10Var = (wz10) continuation;
            int i = wz10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wz10Var.j = i - Level.ALL_INT;
            } else {
                wz10Var = new wz10(this, continuation);
            }
        } else {
            wz10Var = new wz10(this, continuation);
        }
        Object obj3 = wz10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wz10Var.j;
        if (i2 == 0) {
            hzg.W(obj3);
            Set set = (Set) this.c;
            int i3 = 10;
            int iA = rjk.a(jz4.q(10, set));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            Iterator it = set.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                obj = mf5.a;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                long j = ((v30) next).a;
                try {
                    ect ectVar = gct.c;
                    b020Var.g.getClass();
                    try {
                        fctVar = hw5.c(map, j);
                    } catch (Throwable th) {
                        th = th;
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (!(fctVar instanceof fct)) {
                    obj = fctVar;
                }
                linkedHashMap.put(next, (nf5) obj);
            }
            e6x e6xVar = b020Var.r;
            while (true) {
                Object value = e6xVar.getValue();
                Object objC = (f020) value;
                if (objC instanceof e020) {
                    e020 e020Var = (e020) objC;
                    List<c220> list = e020Var.e;
                    ArrayList arrayList = new ArrayList(jz4.q(i3, list));
                    for (c220 b220Var : list) {
                        if (b220Var instanceof b220) {
                            b220 b220Var2 = (b220) b220Var;
                            yhz yhzVar = b220Var2.d;
                            Object obj4 = (nf5) linkedHashMap.get(new v30(yhzVar.a));
                            if (obj4 == null) {
                                obj4 = obj;
                            }
                            b220Var = new b220(b220Var2.a, b220Var2.b, b220Var2.c, yhz.a(yhzVar, null, false, null, obj4 instanceof lf5, 16383), b220Var2.e, obj4);
                        }
                        arrayList.add(b220Var);
                        value = value;
                    }
                    objC = e020.c(e020Var, null, null, null, arrayList, null, false, null, false, null, false, 4079);
                    obj2 = value;
                } else {
                    obj2 = value;
                }
                if (e6xVar.k(obj2, objC)) {
                    break;
                }
                i3 = 10;
            }
            Collection collectionValues = linkedHashMap.values();
            boolean z = false;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    if (((nf5) it2.next()) instanceof lf5) {
                        z = true;
                        break;
                    }
                }
            }
            wz10Var.j = 1;
            if (b020Var.L6(z, wz10Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj3);
        }
        caz cazVar = b020.E;
        b020Var.B6();
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:148:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:178:0x0365  */
    /* JADX WARN: Code duplicated, block: B:179:0x0367 A[Catch: all -> 0x030a, PHI: r0 r1
  0x0367: PHI (r0v24 java.lang.Object) = (r0v23 java.lang.Object), (r0v29 java.lang.Object) binds: [B:177:0x0363, B:169:0x0334] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r1v9 add) = (r1v7 add), (r1v10 add) binds: [B:177:0x0363, B:169:0x0334] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:181:0x036d A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:183:0x037b  */
    /* JADX WARN: Code duplicated, block: B:184:0x037d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0388 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:189:0x039e  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a4 A[DONT_INVERT, PHI: r0 r1 r7
  0x03a4: PHI (r0v35 java.util.Map) = (r0v31 java.util.Map), (r0v43 java.util.Map) binds: [B:186:0x0386, B:191:0x03a2] A[DONT_GENERATE, DONT_INLINE]
  0x03a4: PHI (r1v17 add) = (r1v11 add), (r1v19 add) binds: [B:186:0x0386, B:191:0x03a2] A[DONT_GENERATE, DONT_INLINE]
  0x03a4: PHI (r7v10 dus) = (r7v6 dus), (r7v16 dus) binds: [B:186:0x0386, B:191:0x03a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:193:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03a8 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ae A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b4 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:203:0x03ba A[Catch: all -> 0x030a, TRY_LEAVE, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03be  */
    /* JADX WARN: Code duplicated, block: B:206:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x03c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x03c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x03cb A[Catch: all -> 0x030a, TRY_ENTER, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:213:0x03d5 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:215:0x03db A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:216:0x03e5 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:217:0x040f A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0420 A[Catch: all -> 0x030a, TryCatch #0 {all -> 0x030a, blocks: (B:154:0x0305, B:212:0x03cb, B:219:0x0427, B:213:0x03d5, B:214:0x03da, B:215:0x03db, B:216:0x03e5, B:217:0x040f, B:194:0x03a8, B:197:0x03ae, B:200:0x03b4, B:203:0x03ba, B:185:0x0382, B:187:0x0388, B:169:0x0334, B:179:0x0367, B:181:0x036d, B:218:0x0420, B:176:0x0359), top: B:248:0x02ee }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0473  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0236, code lost:
    
        if (r1.emit(r0, r3) == r2) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0434, code lost:
    
        if (r1.emit(r0, r6) == r2) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x045a, code lost:
    
        if (r1.emit(r0, r6) == r2) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (r1.emit(r0, r3) == r2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0155, code lost:
    
        if (r1.emit(r0, r3) == r2) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v5, types: [add] */
    /* JADX WARN: Type inference failed for: r1v62 */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywr.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ywr(ntw ntwVar, to6 to6Var, MapboxMap mapboxMap) {
        this.b = (byte) 5;
        this.c = ntwVar;
        this.e = to6Var;
        this.d = mapboxMap;
    }

    public /* synthetic */ ywr(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public ywr(add addVar, w520 w520Var, String str) {
        this.b = (byte) 10;
        this.d = addVar;
        this.e = w520Var;
        this.c = str;
    }
}
