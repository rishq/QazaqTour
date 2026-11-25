package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fl5 implements afj {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;

    public fl5(List list, e0t e0tVar) {
        list.getClass();
        e0tVar.getClass();
        this.b = list;
        this.c = e0tVar;
        this.d = new yks();
    }

    @Override // defpackage.afj
    public final void a(t0s t0sVar, qi6 qi6Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                qao qaoVar = qao.b;
                qi6Var.getClass();
                ReentrantReadWriteLock reentrantReadWriteLock = ((yks) obj).a;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int i = 0;
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    List list = (List) obj3;
                    list.getClass();
                    ((e0t) obj2).getClass();
                    Iterator it = list.iterator();
                    while (true) {
                        while (true) {
                            if (!it.hasNext()) {
                                while (i < readHoldCount) {
                                    lock.lock();
                                    i++;
                                }
                                writeLock.unlock();
                                return;
                            }
                            try {
                                afj afjVar = (afj) it.next();
                                afjVar.getClass();
                                afjVar.a(t0sVar, qi6Var);
                                boolean z = z && Intrinsics.f(qaoVar, qaoVar);
                            } catch (Throwable unused) {
                                t0v.WARNING.getClass();
                            }
                        }
                    }
                } catch (Throwable th) {
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    throw th;
                }
                break;
            default:
                qi6Var.getClass();
                Map attributes = t0sVar.getAttributes();
                if (!attributes.containsKey("log.record.uid")) {
                    t0sVar.s("log.record.uid", ((swf) obj3).A());
                }
                t4a t4aVar = t4a.d;
                t4aVar.getClass();
                if (!Intrinsics.f(attributes.get("emb.type"), t4aVar.a)) {
                    for (Map.Entry entry : ((Map) ((Function0) obj2).invoke()).entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (!attributes.containsKey(str)) {
                            t0sVar.s(str, str2);
                        }
                    }
                }
                ((nmg) obj).a(a.c(t0sVar));
                return;
        }
    }

    public fl5(swf swfVar, Function0 function0, dp8 dp8Var) {
        swfVar.getClass();
        function0.getClass();
        dp8Var.getClass();
        this.b = swfVar;
        this.c = function0;
        this.d = dp8Var;
    }
}
