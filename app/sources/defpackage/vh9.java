package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vh9 extends dey {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh9(String str, i6 i6Var) {
        super(str, true);
        this.e = (byte) 2;
        this.f = i6Var;
    }

    @Override // defpackage.dey
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                yh9 yh9Var = (yh9) this.f;
                synchronized (yh9Var) {
                    try {
                        if (yh9Var.m && !yh9Var.n) {
                            try {
                                yh9Var.r();
                            } catch (IOException unused) {
                                yh9Var.o = true;
                            }
                            try {
                                if (yh9Var.g()) {
                                    yh9Var.o();
                                    yh9Var.j = 0;
                                }
                            } catch (IOException unused2) {
                                yh9Var.p = true;
                                yh9Var.h = new i1s(new pd3());
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return -1L;
            case 1:
                e0a e0aVar = (e0a) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                q1s q1sVar = null;
                int i2 = 0;
                for (q1s q1sVar2 : (ConcurrentLinkedQueue) e0aVar.e) {
                    q1sVar2.getClass();
                    synchronized (q1sVar2) {
                        if (e0aVar.b(q1sVar2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - q1sVar2.q;
                            if (j2 > j) {
                                q1sVar = q1sVar2;
                                j = j2;
                            }
                            Unit unit = Unit.a;
                        }
                    }
                }
                long j3 = e0aVar.b;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                q1sVar.getClass();
                synchronized (q1sVar) {
                    if (!q1sVar.p.isEmpty()) {
                        return 0L;
                    }
                    if (q1sVar.q + j != jNanoTime) {
                        return 0L;
                    }
                    q1sVar.j = true;
                    ((ConcurrentLinkedQueue) e0aVar.e).remove(q1sVar);
                    Socket socket = q1sVar.d;
                    socket.getClass();
                    ua20.e(socket);
                    if (!((ConcurrentLinkedQueue) e0aVar.e).isEmpty()) {
                        return 0L;
                    }
                    ((ley) e0aVar.c).a();
                    return 0L;
                }
            default:
                ((Function0) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh9(byte b, Object obj, String str) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }
}
