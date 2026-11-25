package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ds20 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ ds20(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:128:0x020c  */
    /* JADX WARN: Code duplicated, block: B:144:0x024f  */
    /* JADX WARN: Code duplicated, block: B:160:0x028d  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:96:0x018b  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        cs20 cs20Var;
        fs20 fs20Var;
        hs20 hs20Var;
        js20 js20Var;
        ls20 ls20Var;
        ns20 ns20Var;
        ps20 ps20Var;
        rs20 rs20Var;
        ts20 ts20Var;
        u930 u930Var;
        v930 v930Var;
        byte b = this.b;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof cs20) {
                    cs20Var = (cs20) continuation;
                    int i = cs20Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        cs20Var.i = i - Level.ALL_INT;
                    } else {
                        cs20Var = new cs20(this, continuation);
                    }
                } else {
                    cs20Var = new cs20(this, continuation);
                }
                Object obj2 = cs20Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = cs20Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Integer num = new Integer(((vs20) obj).d.o);
                    cs20Var.i = 1;
                    if (addVar.emit(num, cs20Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof fs20) {
                    fs20Var = (fs20) continuation;
                    int i3 = fs20Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        fs20Var.i = i3 - Level.ALL_INT;
                    } else {
                        fs20Var = new fs20(this, continuation);
                    }
                } else {
                    fs20Var = new fs20(this, continuation);
                }
                Object obj3 = fs20Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = fs20Var.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    String str = ((vs20) obj).c;
                    fs20Var.i = 1;
                    if (addVar.emit(str, fs20Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof hs20) {
                    hs20Var = (hs20) continuation;
                    int i5 = hs20Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        hs20Var.i = i5 - Level.ALL_INT;
                    } else {
                        hs20Var = new hs20(this, continuation);
                    }
                } else {
                    hs20Var = new hs20(this, continuation);
                }
                Object obj4 = hs20Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = hs20Var.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    String str2 = ((vs20) obj).d.h;
                    hs20Var.i = 1;
                    if (addVar.emit(str2, hs20Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof js20) {
                    js20Var = (js20) continuation;
                    int i7 = js20Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        js20Var.i = i7 - Level.ALL_INT;
                    } else {
                        js20Var = new js20(this, continuation);
                    }
                } else {
                    js20Var = new js20(this, continuation);
                }
                Object obj5 = js20Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = js20Var.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    Integer num2 = new Integer(((vs20) obj).d.i);
                    js20Var.i = 1;
                    if (addVar.emit(num2, js20Var) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof ls20) {
                    ls20Var = (ls20) continuation;
                    int i9 = ls20Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        ls20Var.i = i9 - Level.ALL_INT;
                    } else {
                        ls20Var = new ls20(this, continuation);
                    }
                } else {
                    ls20Var = new ls20(this, continuation);
                }
                Object obj6 = ls20Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = ls20Var.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    String str3 = ((vs20) obj).d.j;
                    ls20Var.i = 1;
                    if (addVar.emit(str3, ls20Var) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof ns20) {
                    ns20Var = (ns20) continuation;
                    int i11 = ns20Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        ns20Var.i = i11 - Level.ALL_INT;
                    } else {
                        ns20Var = new ns20(this, continuation);
                    }
                } else {
                    ns20Var = new ns20(this, continuation);
                }
                Object obj7 = ns20Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = ns20Var.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    Integer num3 = new Integer(((vs20) obj).d.k);
                    ns20Var.i = 1;
                    if (addVar.emit(num3, ns20Var) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof ps20) {
                    ps20Var = (ps20) continuation;
                    int i13 = ps20Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        ps20Var.i = i13 - Level.ALL_INT;
                    } else {
                        ps20Var = new ps20(this, continuation);
                    }
                } else {
                    ps20Var = new ps20(this, continuation);
                }
                Object obj8 = ps20Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = ps20Var.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    Integer num4 = new Integer(((vs20) obj).d.n);
                    ps20Var.i = 1;
                    if (addVar.emit(num4, ps20Var) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof rs20) {
                    rs20Var = (rs20) continuation;
                    int i15 = rs20Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        rs20Var.i = i15 - Level.ALL_INT;
                    } else {
                        rs20Var = new rs20(this, continuation);
                    }
                } else {
                    rs20Var = new rs20(this, continuation);
                }
                Object obj9 = rs20Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = rs20Var.i;
                if (i16 == 0) {
                    hzg.W(obj9);
                    Integer num5 = new Integer(((vs20) obj).d.l);
                    rs20Var.i = 1;
                    if (addVar.emit(num5, rs20Var) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof ts20) {
                    ts20Var = (ts20) continuation;
                    int i17 = ts20Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        ts20Var.i = i17 - Level.ALL_INT;
                    } else {
                        ts20Var = new ts20(this, continuation);
                    }
                } else {
                    ts20Var = new ts20(this, continuation);
                }
                Object obj10 = ts20Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = ts20Var.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    Boolean boolValueOf = Boolean.valueOf(((vs20) obj).d.m);
                    ts20Var.i = 1;
                    if (addVar.emit(boolValueOf, ts20Var) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof u930) {
                    u930Var = (u930) continuation;
                    int i19 = u930Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        u930Var.i = i19 - Level.ALL_INT;
                    } else {
                        u930Var = new u930(this, continuation);
                    }
                } else {
                    u930Var = new u930(this, continuation);
                }
                Object obj11 = u930Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = u930Var.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((s930) it.next()).a());
                    }
                    u930Var.i = 1;
                    if (addVar.emit(arrayList, u930Var) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            default:
                if (continuation instanceof v930) {
                    v930Var = (v930) continuation;
                    int i21 = v930Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        v930Var.i = i21 - Level.ALL_INT;
                    } else {
                        v930Var = new v930(this, continuation);
                    }
                } else {
                    v930Var = new v930(this, continuation);
                }
                Object obj12 = v930Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = v930Var.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    s930 s930Var = (s930) CollectionsKt.firstOrNull((List) obj);
                    u830 u830VarA = s930Var != null ? s930Var.a() : null;
                    v930Var.i = 1;
                    if (addVar.emit(u830VarA, v930Var) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
        }
    }
}
