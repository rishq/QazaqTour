package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dzn implements add {
    public final /* synthetic */ add b;
    public final /* synthetic */ boolean c;

    public dzn(add addVar, boolean z) {
        this.b = addVar;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        czn cznVar;
        if (continuation instanceof czn) {
            cznVar = (czn) continuation;
            int i = cznVar.i;
            if ((i & Level.ALL_INT) != 0) {
                cznVar.i = i - Level.ALL_INT;
            } else {
                cznVar = new czn(this, continuation);
            }
        } else {
            cznVar = new czn(this, continuation);
        }
        Object obj2 = cznVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cznVar.i;
        if (i2 == 0) {
            hzg.W(obj2);
            Pair pair = new Pair((List) obj, Boolean.valueOf(this.c));
            cznVar.i = 1;
            if (this.b.emit(pair, cznVar) == vo6Var) {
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
    }
}
