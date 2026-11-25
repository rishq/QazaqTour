package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dd1 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dd1(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object b(Map map, Continuation continuation) {
        nxx nxxVar;
        sxx sxxVar = (sxx) this.d;
        if (continuation instanceof nxx) {
            nxxVar = (nxx) continuation;
            int i = nxxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                nxxVar.k = i - Level.ALL_INT;
            } else {
                nxxVar = new nxx(this, continuation);
            }
        } else {
            nxxVar = new nxx(this, continuation);
        }
        Object obj = nxxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nxxVar.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                Float fK = oo3.K(this.c, map);
                if (fK == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                float fFloatValue = fK.floatValue();
                te1 te1Var = (te1) this.e;
                nxxVar.h = map;
                nxxVar.k = 1;
                if (sxxVar.a(fFloatValue, te1Var, nxxVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map = nxxVar.h;
                hzg.W(obj);
            }
            fqw fqwVar = sxxVar.g;
            uhl uhlVar = sxxVar.c;
            float fG = fqwVar.g();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Math.abs(((Number) entry.getKey()).floatValue() - fG) < 0.5f) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Object objV = CollectionsKt.V(linkedHashMap.values());
            if (objV == null) {
                objV = ((nqw) uhlVar).getValue();
            }
            ((nqw) uhlVar).setValue(objV);
            return Unit.a;
        } catch (Throwable th) {
            fqw fqwVar2 = sxxVar.g;
            uhl uhlVar2 = sxxVar.c;
            float fG2 = fqwVar2.g();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map.entrySet()) {
                if (Math.abs(((Number) entry2.getKey()).floatValue() - fG2) < 0.5f) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Object objV2 = CollectionsKt.V(linkedHashMap2.values());
            if (objV2 == null) {
                objV2 = ((nqw) uhlVar2).getValue();
            }
            ((nqw) uhlVar2).setValue(objV2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r6.emit(r12, r0) == r13) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (defpackage.eo1.r(r6, r12, r5, r0) == r13) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        if (r6.emit(r12, r0) == r13) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d4, code lost:
    
        if (r6.emit(r12, r0) == r13) goto L57;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
