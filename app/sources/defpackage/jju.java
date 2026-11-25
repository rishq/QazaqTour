package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jju implements iju {
    public final Function1 b;
    public final nhl c;
    public nhl d;

    public jju(Map map, Function1 function1) {
        nhl nhlVar;
        this.b = function1;
        if (map == null || map.isEmpty()) {
            nhlVar = null;
        } else {
            nhlVar = new nhl(map.size());
            for (Map.Entry entry : map.entrySet()) {
                nhlVar.l(entry.getKey(), entry.getValue());
            }
        }
        this.c = nhlVar;
    }

    @Override // defpackage.iju
    public final hju a(String str, Function0 function0) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!CharsKt.c(str.charAt(i))) {
                nhl nhlVar = this.d;
                if (nhlVar == null) {
                    long[] jArr = juu.a;
                    nhlVar = new nhl();
                    this.d = nhlVar;
                }
                Object objG = nhlVar.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    nhlVar.l(str, objG);
                }
                ((List) objG).add(function0);
                return new c9j((Object) nhlVar, (Object) str, (Object) function0, (byte) 9);
            }
        }
        k530.l("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.iju
    public final boolean d(Object obj) {
        return ((Boolean) this.b.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    @Override // defpackage.iju
    public final Map e() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        nhl nhlVar = this.c;
        if (nhlVar == null && this.d == null) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        int i3 = 0;
        int i4 = nhlVar != null ? nhlVar.e : 0;
        nhl nhlVar2 = this.d;
        HashMap map = new HashMap(i4 + (nhlVar2 != null ? nhlVar2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (nhlVar != null) {
            Object[] objArr = nhlVar.b;
            Object[] objArr2 = nhlVar.c;
            long[] jArr3 = nhlVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        nhl nhlVar3 = this.d;
        if (nhlVar3 != null) {
            Object[] objArr3 = nhlVar3.b;
            Object[] objArr4 = nhlVar3.c;
            long[] jArr4 = nhlVar3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objInvoke = ((Function0) list.get(i3)).invoke();
                                    if (objInvoke != null) {
                                        if (!d(objInvoke)) {
                                            k530.d(al6.p0(objInvoke));
                                            return null;
                                        }
                                        map.put(str, iz4.f(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((Function0) list.get(i3)).invoke();
                                        if (objInvoke2 != null && !d(objInvoke2)) {
                                            k530.d(al6.p0(objInvoke2));
                                            return null;
                                        }
                                        arrayList.add(objInvoke2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // defpackage.iju
    public final Object f(String str) {
        nhl nhlVar = this.c;
        List list = nhlVar != null ? (List) nhlVar.j(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && nhlVar != null) {
            List listSubList = list.subList(1, list.size());
            int iF = nhlVar.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = nhlVar.c;
            Object obj = objArr[iF];
            nhlVar.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
