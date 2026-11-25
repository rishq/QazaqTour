package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class yej implements t0s {
    public final v2y a;
    public final Long b;
    public final yvv c;
    public final String d;
    public final String e;
    public final auw f;
    public final v2y g;

    public yej(hat hatVar, ttg ttgVar, long j, String str, String str2, yvv yvvVar, auw auwVar, ad2 ad2Var) {
        hatVar.getClass();
        auwVar.getClass();
        this.a = myh.b(new v5j((byte) 11));
        this.b = Long.valueOf(j);
        this.c = yvvVar;
        this.d = str2;
        this.e = str;
        this.f = auwVar;
        this.g = myh.b(new rog(ad2Var, (byte) 28));
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        str.getClass();
        list.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().B(str, list);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        str.getClass();
        list.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().D(str, list);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        str.getClass();
        list.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().F(str, list);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.t0s
    public final String G() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.d;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.t0s
    public final auw a() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.f;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.t0s
    public final Long b() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.b;
        } finally {
            lock.unlock();
        }
    }

    public final ub2 d() {
        return (ub2) this.g.getValue();
    }

    public final yks f() {
        return (yks) this.a.getValue();
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return sjk.m(sjk.m(d().c));
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.t0s
    public final Object getBody() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.e;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.t0s
    public final yvv i() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.c;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().k(d, str);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().l(str, arrayList);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().p(str, z);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        str.getClass();
        str2.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().s(str, str2);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().u(j, str);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().x(str, bArr);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        str.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = f().a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            d().z(str, kh1Var);
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
