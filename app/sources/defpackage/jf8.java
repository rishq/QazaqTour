package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jf8 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ String d;

    public /* synthetic */ jf8(add addVar, etp etpVar, String str, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        if8 if8Var;
        rsp rspVar;
        Object fctVar;
        usp uspVar;
        btp btpVar;
        byte b = this.b;
        String str = this.d;
        add addVar = this.c;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof if8) {
                    if8Var = (if8) continuation;
                    int i = if8Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        if8Var.i = i - Level.ALL_INT;
                    } else {
                        if8Var = new if8(this, continuation);
                    }
                } else {
                    if8Var = new if8(this, continuation);
                }
                Object obj3 = if8Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = if8Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ((tfg) obj).b) {
                        if (((f9v) obj4).a(str)) {
                            arrayList.add(obj4);
                        }
                    }
                    tfg tfgVarC0 = isg.c0(arrayList);
                    if8Var.i = 1;
                    if (addVar.emit(tfgVarC0, if8Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof rsp) {
                    rspVar = (rsp) continuation;
                    int i3 = rspVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        rspVar.i = i3 - Level.ALL_INT;
                    } else {
                        rspVar = new rsp(this, continuation);
                    }
                } else {
                    rspVar = new rsp(this, continuation);
                }
                Object obj5 = rspVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = rspVar.i;
                if (i4 == 0) {
                    hzg.W(obj5);
                    String str2 = (String) ((ghl) obj).c(new d0r(str));
                    if (str2 != null) {
                        try {
                            ect ectVar = gct.c;
                            t8h t8hVar = u8h.d;
                            t8hVar.getClass();
                            fctVar = (d4b) t8hVar.b(d4b.Companion.serializer(), str2);
                        } catch (Throwable th) {
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                        obj2 = (d4b) (fctVar instanceof fct ? null : fctVar);
                    }
                    rspVar.i = 1;
                    if (addVar.emit(obj2, rspVar) == vo6Var2) {
                        return vo6Var2;
                    }
                    break;
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof usp) {
                    uspVar = (usp) continuation;
                    int i5 = uspVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        uspVar.i = i5 - Level.ALL_INT;
                    } else {
                        uspVar = new usp(this, continuation);
                    }
                } else {
                    uspVar = new usp(this, continuation);
                }
                Object obj6 = uspVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = uspVar.i;
                if (i6 == 0) {
                    hzg.W(obj6);
                    Boolean boolValueOf = Boolean.valueOf(((Set) obj).contains(str));
                    uspVar.i = 1;
                    if (addVar.emit(boolValueOf, uspVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            default:
                if (continuation instanceof btp) {
                    btpVar = (btp) continuation;
                    int i7 = btpVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        btpVar.i = i7 - Level.ALL_INT;
                    } else {
                        btpVar = new btp(this, continuation);
                    }
                } else {
                    btpVar = new btp(this, continuation);
                }
                Object obj7 = btpVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = btpVar.i;
                if (i8 == 0) {
                    hzg.W(obj7);
                    List listI = etp.i((ghl) obj, str);
                    btpVar.i = 1;
                    if (addVar.emit(listI, btpVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ jf8(add addVar, String str, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = str;
    }
}
