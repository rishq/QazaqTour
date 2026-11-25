package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cu6 extends lwx implements Function2 {
    public ListId h;
    public Long i;
    public j020 j;
    public ListId k;
    public String l;
    public String m;
    public byte n;
    public final /* synthetic */ ListId o;
    public final /* synthetic */ tt6 p;
    public final /* synthetic */ du6 q;
    public final /* synthetic */ ck0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu6(ListId listId, tt6 tt6Var, du6 du6Var, ck0 ck0Var, Continuation continuation) {
        super(2, continuation);
        this.o = listId;
        this.p = tt6Var;
        this.q = du6Var;
        this.r = ck0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new cu6(this.o, this.p, this.q, this.r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((cu6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a A[ADDED_TO_REGION] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Long lA0;
        Long l;
        ListId listId;
        j020 j020Var;
        Object objI;
        Object objH;
        ListId listId2;
        String str;
        String name;
        Object objD6;
        String str2;
        j020 j020Var2;
        String description;
        Object obj2;
        boolean zG;
        ListId listId3 = this.o;
        long jB = listId3.b;
        long jE = listId3.c;
        du6 du6Var = this.q;
        o220 o220Var = du6Var.f;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.n;
        tt6 tt6Var = this.p;
        if (b != 0) {
            if (b == 1) {
                lA0 = this.i;
                listId = this.h;
                hzg.W(obj);
                objH = ((gct) obj).b;
                ect ectVar = gct.c;
                j020Var = (j020) (objH instanceof fct ? null : objH);
            } else if (b == 2) {
                lA0 = this.i;
                listId = this.h;
                hzg.W(obj);
                objI = ((gct) obj).b;
                ect ectVar2 = gct.c;
                if (objI instanceof fct) {
                    obj2 = null;
                } else {
                    obj2 = objI;
                }
                j020Var = (j020) obj2;
            } else {
                if (b != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = this.m;
                String str3 = this.l;
                listId2 = this.k;
                j020Var2 = this.j;
                l = this.i;
                ListId listId4 = this.h;
                hzg.W(obj);
                str2 = str3;
                listId = listId4;
                objD6 = obj;
            }
            String str4 = str;
            ListId listId5 = listId2;
            a aVar = (a) objD6;
            mgl mglVar = du6Var.l;
            gu6 gu6VarC6 = du6Var.C6();
            if (j020Var2 != null) {
                zG = j020Var2.g();
            } else {
                zG = false;
            }
            boolean z = zG;
            gu6VarC6.getClass();
            listId5.getClass();
            str2.getClass();
            str4.getClass();
            aVar.getClass();
            mglVar.k(gu6.a(gu6VarC6, str2, str4, tt6Var, listId5, 0, aVar, z, this.r, 48));
            if (listId == null && l == null) {
                hpr hprVar = du6Var.n;
                du6Var.g.getClass();
                hprVar.g(new lw5((byte) 5));
            }
            return Unit.a;
        }
        hzg.W(obj);
        ListId listId6 = x2j.l0(jE) != null ? listId3 : null;
        lA0 = hzg.a0(jB);
        boolean z2 = tt6Var instanceof rt6;
        if (z2 && listId6 != null) {
            this.h = listId6;
            this.i = lA0;
            this.n = (byte) 1;
            objH = ((p320) o220Var).h(jE, this);
            if (objH != vo6Var) {
                listId = listId6;
                ect ectVar3 = gct.c;
                j020Var = (j020) (objH instanceof fct ? null : objH);
            }
        } else if (!z2 || lA0 == null) {
            l = lA0;
            listId = listId6;
            j020Var = null;
            if (j020Var != null) {
                jE = j020Var.e();
            }
            if (j020Var != null) {
                jB = j020Var.b();
            }
            listId2 = new ListId(jB, jE);
            str = "";
            if (j020Var != null || (name = j020Var.getName()) == null) {
                name = "";
            }
            if (j020Var != null && (description = j020Var.getDescription()) != null) {
                str = description;
            }
            this.h = listId;
            this.i = l;
            this.j = j020Var;
            this.k = listId2;
            this.l = name;
            this.m = str;
            this.n = (byte) 3;
            objD6 = du6Var.D6(listId2, tt6Var, this);
            if (objD6 != vo6Var) {
                str2 = name;
                j020Var2 = j020Var;
                String str5 = str;
                ListId listId7 = listId2;
                a aVar2 = (a) objD6;
                mgl mglVar2 = du6Var.l;
                gu6 gu6VarC7 = du6Var.C6();
                if (j020Var2 != null) {
                    zG = j020Var2.g();
                } else {
                    zG = false;
                }
                boolean z3 = zG;
                gu6VarC7.getClass();
                listId7.getClass();
                str2.getClass();
                str5.getClass();
                aVar2.getClass();
                mglVar2.k(gu6.a(gu6VarC7, str2, str5, tt6Var, listId7, 0, aVar2, z3, this.r, 48));
                if (listId == null) {
                    hpr hprVar2 = du6Var.n;
                    du6Var.g.getClass();
                    hprVar2.g(new lw5((byte) 5));
                }
                return Unit.a;
            }
        } else {
            long jLongValue = lA0.longValue();
            long jP = du6Var.c.k.p();
            this.h = listId6;
            this.i = lA0;
            this.n = (byte) 2;
            objI = ((p320) o220Var).i(jLongValue, jP, this);
            if (objI != vo6Var) {
                lA0 = lA0;
                listId = listId6;
                ect ectVar4 = gct.c;
                if (objI instanceof fct) {
                    obj2 = null;
                } else {
                    obj2 = objI;
                }
                j020Var = (j020) obj2;
            }
        }
        return vo6Var;
        l = lA0;
        if (j020Var != null) {
            jE = j020Var.e();
        }
        if (j020Var != null) {
            jB = j020Var.b();
        }
        listId2 = new ListId(jB, jE);
        str = "";
        if (j020Var != null) {
            name = "";
        } else {
            name = "";
        }
        if (j020Var != null) {
            str = description;
        }
        this.h = listId;
        this.i = l;
        this.j = j020Var;
        this.k = listId2;
        this.l = name;
        this.m = str;
        this.n = (byte) 3;
        objD6 = du6Var.D6(listId2, tt6Var, this);
        if (objD6 != vo6Var) {
            str2 = name;
            j020Var2 = j020Var;
            String str6 = str;
            ListId listId8 = listId2;
            a aVar3 = (a) objD6;
            mgl mglVar3 = du6Var.l;
            gu6 gu6VarC8 = du6Var.C6();
            if (j020Var2 != null) {
                zG = j020Var2.g();
            } else {
                zG = false;
            }
            boolean z4 = zG;
            gu6VarC8.getClass();
            listId8.getClass();
            str2.getClass();
            str6.getClass();
            aVar3.getClass();
            mglVar3.k(gu6.a(gu6VarC8, str2, str6, tt6Var, listId8, 0, aVar3, z4, this.r, 48));
            if (listId == null) {
                hpr hprVar3 = du6Var.n;
                du6Var.g.getClass();
                hprVar3.g(new lw5((byte) 5));
            }
            return Unit.a;
        }
        return vo6Var;
    }
}
