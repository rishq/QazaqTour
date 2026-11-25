package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ktq extends lwx implements Function1 {
    public otq h;
    public byte i;
    public final /* synthetic */ otq j;
    public final /* synthetic */ j020 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ to6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ktq(otq otqVar, j020 j020Var, long j, to6 to6Var, Continuation continuation) {
        super(1, continuation);
        this.j = otqVar;
        this.k = j020Var;
        this.l = j;
        this.m = to6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new ktq(this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ktq) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x011d  */
    /* JADX WARN: Code duplicated, block: B:40:0x013d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0160  */
    /* JADX WARN: Code duplicated, block: B:50:0x0164  */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x016b, please report this as an issue */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        otq otqVar;
        Object objK0;
        otq otqVar2;
        int i;
        y1x y1xVar;
        r320 r320Var;
        List list;
        long jB;
        uu4 uu4Var;
        Fragment fragmentF;
        ContentListFragment contentListFragment;
        y1x y1xVar2;
        otq otqVar3 = this.j;
        ofy ofyVar = otqVar3.e;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        j020 j020Var = this.k;
        Continuation continuation = null;
        if (b == 0) {
            hzg.W(obj);
            tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", "Execute checks for collaborators and sync timestamps for collaborative list ".concat(l220.d(j020Var.b())), null, 12);
            qx4 qx4Var = otqVar3.c;
            long jB2 = j020Var.b();
            this.h = otqVar3;
            this.i = (byte) 1;
            objD = qx4Var.d(jB2, true, this);
            if (objD != vo6Var) {
                otqVar = otqVar3;
            }
            return vo6Var;
        }
        if (b == 1) {
            otq otqVar4 = this.h;
            hzg.W(obj);
            otqVar = otqVar4;
            objD = obj;
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            otqVar2 = this.h;
            hzg.W(obj);
            objK0 = obj;
        }
        if (objK0 instanceof n220) {
            r320Var = ((n220) objK0).a;
            list = r320Var.c;
            jB = j020Var.b();
            if (r320Var.a.contains(new l220(jB)) || r320Var.b.contains(new l220(jB)) || list.contains(new l220(jB))) {
                uu4Var = otqVar3.a;
                tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", d6e.B("Current collab list ID ", l220.d(j020Var.b()), " is updated per sync timestamps, invoking sync callback"), null, 12);
                uu4Var.getClass();
                to6 to6Var = this.m;
                to6Var.getClass();
                ln1.f0(to6Var, null, null, new l0(uu4Var, continuation, (byte) 27), 3);
                if (list.contains(new l220(j020Var.b()))) {
                    tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "List was deleted, stopping polling", null, null, null, 28);
                    fragmentF = uu4Var.b.getSupportFragmentManager().F("ContentListFragment");
                    if (fragmentF instanceof ContentListFragment) {
                        contentListFragment = (ContentListFragment) fragmentF;
                    } else {
                        contentListFragment = null;
                    }
                    if (contentListFragment != null) {
                        ln1.f0(nn1.H(contentListFragment), null, null, new p1(contentListFragment, new tu4(contentListFragment, (byte) 0), continuation, (byte) 21), 3);
                    }
                    y1xVar2 = otqVar3.f;
                    if (y1xVar2 != null) {
                        y1xVar2.a(null);
                    }
                }
            }
        } else if (objK0 instanceof Throwable) {
            i = otqVar2.g + 1;
            otqVar2.g = i;
            if (i >= 2) {
                tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "Failed to fetch lists to sync, stopping polling because max retries has been exceeded. Error: " + ((Throwable) objK0), null, null, null, 28);
                y1xVar = otqVar3.f;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
            }
        }
        return Unit.a;
        if (!(objD instanceof lx4) && (objD instanceof kx4)) {
            int i2 = otqVar.g + 1;
            otqVar.g = i2;
            if (i2 >= 2) {
                tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "Failed to fetch collaborators, stopping polling because max retries has been exceeded. Error: " + ((kx4) objD), null, null, null, 28);
                y1x y1xVar3 = otqVar3.f;
                if (y1xVar3 != null) {
                    y1xVar3.a(null);
                }
            }
        }
        o220 o220Var = otqVar3.b;
        this.h = otqVar3;
        this.i = (byte) 2;
        p320 p320Var = (p320) o220Var;
        objK0 = ln1.K0(p320Var.c, new u220(p320Var, this.l, continuation, (byte) 2), this);
        if (objK0 != vo6Var) {
            otqVar2 = otqVar3;
            if (objK0 instanceof n220) {
                r320Var = ((n220) objK0).a;
                list = r320Var.c;
                jB = j020Var.b();
                if (r320Var.a.contains(new l220(jB))) {
                    uu4Var = otqVar3.a;
                    tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", d6e.B("Current collab list ID ", l220.d(j020Var.b()), " is updated per sync timestamps, invoking sync callback"), null, 12);
                    uu4Var.getClass();
                    to6 to6Var2 = this.m;
                    to6Var2.getClass();
                    ln1.f0(to6Var2, null, null, new l0(uu4Var, continuation, (byte) 27), 3);
                    if (list.contains(new l220(j020Var.b()))) {
                        tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "List was deleted, stopping polling", null, null, null, 28);
                        fragmentF = uu4Var.b.getSupportFragmentManager().F("ContentListFragment");
                        if (fragmentF instanceof ContentListFragment) {
                            contentListFragment = (ContentListFragment) fragmentF;
                        } else {
                            contentListFragment = null;
                        }
                        if (contentListFragment != null) {
                            ln1.f0(nn1.H(contentListFragment), null, null, new p1(contentListFragment, new tu4(contentListFragment, (byte) 0), continuation, (byte) 21), 3);
                        }
                        y1xVar2 = otqVar3.f;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                    }
                } else {
                    uu4Var = otqVar3.a;
                    tfj.i(ofyVar.a(), "PollForCollaborativeListUseCase", d6e.B("Current collab list ID ", l220.d(j020Var.b()), " is updated per sync timestamps, invoking sync callback"), null, 12);
                    uu4Var.getClass();
                    to6 to6Var3 = this.m;
                    to6Var3.getClass();
                    ln1.f0(to6Var3, null, null, new l0(uu4Var, continuation, (byte) 27), 3);
                    if (list.contains(new l220(j020Var.b()))) {
                        tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "List was deleted, stopping polling", null, null, null, 28);
                        fragmentF = uu4Var.b.getSupportFragmentManager().F("ContentListFragment");
                        if (fragmentF instanceof ContentListFragment) {
                            contentListFragment = (ContentListFragment) fragmentF;
                        } else {
                            contentListFragment = null;
                        }
                        if (contentListFragment != null) {
                            ln1.f0(nn1.H(contentListFragment), null, null, new p1(contentListFragment, new tu4(contentListFragment, (byte) 0), continuation, (byte) 21), 3);
                        }
                        y1xVar2 = otqVar3.f;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                    }
                }
            } else if (objK0 instanceof Throwable) {
                i = otqVar2.g + 1;
                otqVar2.g = i;
                if (i >= 2) {
                    tfj.h(ofyVar.a(), "PollForCollaborativeListUseCase", "Failed to fetch lists to sync, stopping polling because max retries has been exceeded. Error: " + ((Throwable) objK0), null, null, null, 28);
                    y1xVar = otqVar3.f;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                }
            }
            return Unit.a;
        }
        return vo6Var;
    }
}
