package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k1a implements add {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ add c;
    public final /* synthetic */ tfg d;

    public k1a(add addVar, w07 w07Var, tfg tfgVar) {
        this.c = addVar;
        this.d = tfgVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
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
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        j1a j1aVar;
        Object next;
        aoo aooVar;
        byte b = this.b;
        tfg tfgVarH = this.d;
        add addVar = this.c;
        Object obj2 = null;
        obj2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof j1a) {
                    j1aVar = (j1a) continuation;
                    int i = j1aVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        j1aVar.i = i - Level.ALL_INT;
                    } else {
                        j1aVar = new j1a(this, continuation);
                    }
                } else {
                    j1aVar = new j1a(this, continuation);
                }
                Object obj3 = j1aVar.h;
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                int i2 = j1aVar.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    vie vieVarN = c0f.N((Location) obj);
                    tfgVarH.getClass();
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVarH));
                    for (t2a t2aVar : tfgVarH.b) {
                        arrayList.add(new Pair(new n3l(t2aVar.a), new n3l(((vie) t2aVar.i.getValue()).b(vieVarN) / 0.001d)));
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            double d = ((n3l) ((Pair) next).c).a;
                            do {
                                Object next2 = it.next();
                                double d2 = ((n3l) ((Pair) next2).c).a;
                                if (Double.compare(d, d2) > 0) {
                                    next = next2;
                                    d = d2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    Pair pair = (Pair) next;
                    if (pair != null) {
                        if (((n3l) pair.c).a > 50.0d) {
                            pair = null;
                        }
                        if (pair != null) {
                            obj2 = (n3l) pair.b;
                        }
                    }
                    j1aVar.i = 1;
                    if (addVar.emit(obj2, j1aVar) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            default:
                if (continuation instanceof aoo) {
                    aooVar = (aoo) continuation;
                    int i3 = aooVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        aooVar.i = i3 - Level.ALL_INT;
                    } else {
                        aooVar = new aoo(this, continuation);
                    }
                } else {
                    aooVar = new aoo(this, continuation);
                }
                Object obj5 = aooVar.h;
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                int i4 = aooVar.i;
                if (i4 == 0) {
                    hzg.W(obj5);
                    w7s w7sVar = (w7s) obj;
                    u7s u7sVar = w7sVar instanceof u7s ? (u7s) w7sVar : null;
                    if (tfgVarH == null) {
                        tfgVarH = isg.H(new hp5[0]);
                    }
                    Object cnoVar = new cno(u7sVar, tfgVarH);
                    aooVar.i = 1;
                    if (addVar.emit(cnoVar, aooVar) == obj6) {
                        return obj6;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
        }
    }

    public k1a(add addVar, tfg tfgVar) {
        this.c = addVar;
        this.d = tfgVar;
    }
}
