package defpackage;

import android.os.Looper;
import androidx.activity.ComponentActivity;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kk implements il20 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ kk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x01da  */
    /* JADX WARN: Code duplicated, block: B:34:0x01de  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.il20
    public final bl20 a(Class cls, fgl fglVar) {
        bl20 bl20Var;
        Closeable closeable;
        fl20 fl20Var;
        gl20 gl20Var;
        Function1 function1;
        bl20 bl20Var2 = null;
        switch (this.a) {
            case 0:
                wgw wgwVar = new wgw(fglVar);
                return new mk(new tx7(((p28) ((lk) ml6.D(lk.class, kf60.B(((ComponentActivity) this.b).getApplicationContext())))).L0, new fv5(), wgwVar), wgwVar);
            case 1:
                final qct qctVar = new qct();
                i550 i550Var = (i550) this.b;
                l38 l38Var = new l38((p28) i550Var.c, (tx7) i550Var.d, new vo5(), new gsv((byte) 23), new ypu((byte) 6), uq50.z(fglVar));
                l38 l38Var2 = (l38) ((iuf) ml6.D(iuf.class, l38Var));
                l38Var2.getClass();
                pl1 pl1VarA = xfg.a(21);
                pl1VarA.g("rm", l38Var2.g);
                pl1VarA.g("bv", l38Var2.i);
                pl1VarA.g("ztd", l38Var2.E);
                pl1VarA.g("vof", l38Var2.H);
                pl1VarA.g("xck", l38Var2.I);
                pl1VarA.g("rwk", l38Var2.K);
                pl1VarA.g("drq", l38Var2.L);
                pl1VarA.g("j4r", l38Var2.M);
                pl1VarA.g("wlt", l38Var2.Q);
                pl1VarA.g("nst", l38Var2.U);
                pl1VarA.g("d7x", l38Var2.V);
                pl1VarA.g("n7x", l38Var2.W);
                pl1VarA.g("mux", l38Var2.X);
                pl1VarA.g("c6z", l38Var2.Y);
                pl1VarA.g("qkz", l38Var2.h0);
                pl1VarA.g("imz", l38Var2.i0);
                pl1VarA.g("fvz", l38Var2.k0);
                pl1VarA.g("w200", l38Var2.m0);
                pl1VarA.g("s600", l38Var2.n0);
                pl1VarA.g("cm00", l38Var2.r0);
                pl1VarA.g("ge30", l38Var2.t0);
                eor eorVar = (eor) pl1VarA.d(true).get(cls.getName());
                Function1 function2 = (Function1) fglVar.a.get(juf.d);
                l38 l38Var3 = (l38) ((iuf) ml6.D(iuf.class, l38Var));
                l38Var3.getClass();
                pl1 pl1VarA2 = xfg.a(7);
                pl1VarA2.g("ukf", l38Var3.u0.get());
                pl1VarA2.g("anj", l38Var3.v0.get());
                pl1VarA2.g("dzp", l38Var3.w0.get());
                pl1VarA2.g("stt", l38Var3.x0.get());
                pl1VarA2.g("snz", l38Var3.y0.get());
                pl1VarA2.g("n500", l38Var3.G0.get());
                pl1VarA2.g("hd30", l38Var3.I0.get());
                Object obj = pl1VarA2.d(true).get(cls.getName());
                if (obj == null) {
                    if (function2 != null) {
                        b31.h("Found creation callback but class ", cls.getName(), " does not have an assisted factory specified in @HiltViewModel.");
                    } else if (eorVar != null) {
                        bl20Var = (bl20) eorVar.get();
                        bl20Var2 = bl20Var;
                        closeable = new Closeable() { // from class: guf
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                if (gfj.b == null) {
                                    gfj.b = Looper.getMainLooper().getThread();
                                }
                                if (Thread.currentThread() != gfj.b) {
                                    k530.f("Must be called on the Main thread.");
                                    return;
                                }
                                Iterator it = qctVar.a.iterator();
                                if (it.hasNext()) {
                                    throw u.e(it);
                                }
                            }
                        };
                        bl20Var2.getClass();
                        fl20Var = bl20Var2.b;
                        if (fl20Var.d) {
                            fl20.c(closeable);
                        } else {
                            synchronized (fl20Var.a) {
                                fl20Var.c.add(closeable);
                                Unit unit = Unit.a;
                            }
                        }
                    } else {
                        b31.h("Expected the @HiltViewModel-annotated class ", cls.getName(), " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                } else if (eorVar != null) {
                    ktg.q("Found the @HiltViewModel-annotated class ", cls.getName(), " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                } else if (function2 != null) {
                    bl20Var = (bl20) function2.invoke(obj);
                    bl20Var2 = bl20Var;
                    closeable = new Closeable() { // from class: guf
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            if (gfj.b == null) {
                                gfj.b = Looper.getMainLooper().getThread();
                            }
                            if (Thread.currentThread() != gfj.b) {
                                k530.f("Must be called on the Main thread.");
                                return;
                            }
                            Iterator it = qctVar.a.iterator();
                            if (it.hasNext()) {
                                throw u.e(it);
                            }
                        }
                    };
                    bl20Var2.getClass();
                    fl20Var = bl20Var2.b;
                    if (fl20Var.d) {
                        fl20.c(closeable);
                    } else {
                        synchronized (fl20Var.a) {
                            fl20Var.c.add(closeable);
                            Unit unit2 = Unit.a;
                        }
                    }
                } else {
                    b31.h("Found @HiltViewModel-annotated class ", cls.getName(), " using @AssistedInject but no creation callback was provided in CreationExtras.");
                }
                return bl20Var2;
            default:
                ceh cehVarB = tos.a.b(cls);
                gl20[] gl20VarArr = (gl20[]) this.b;
                gl20[] gl20VarArr2 = (gl20[]) Arrays.copyOf(gl20VarArr, gl20VarArr.length);
                int length = gl20VarArr2.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        gl20Var = gl20VarArr2[i];
                        if (!Intrinsics.f(gl20Var.a, cehVarB)) {
                            i++;
                        }
                    } else {
                        gl20Var = null;
                    }
                }
                bl20 bl20Var3 = (gl20Var == null || (function1 = gl20Var.b) == null) ? null : (bl20) function1.invoke(fglVar);
                if (bl20Var3 != null) {
                    return bl20Var3;
                }
                bwm.s(cehVarB.t(), "No initializer set for given class ");
                return null;
        }
    }
}
