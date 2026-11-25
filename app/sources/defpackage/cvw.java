package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cvw implements w0s, vb2, yuw {
    public final evw a;
    public final long b;
    public final auw c;
    public final t6 d;
    public final v2y e;
    public bvw f;
    public final guw g;
    public String h;
    public k92 i;
    public final ArrayList j;
    public final ArrayList k;
    public Long l;
    public final v2y m;

    public cvw(xp30 xp30Var, evw evwVar, String str, suw suwVar, long j, ttg ttgVar, hat hatVar, auw auwVar, guw guwVar, t6 t6Var, List list) {
        xp30Var.getClass();
        suwVar.getClass();
        hatVar.getClass();
        list.getClass();
        this.a = evwVar;
        this.b = j;
        this.c = auwVar;
        this.d = t6Var;
        this.e = myh.b(new qtw((byte) 5));
        this.f = bvw.STARTED;
        this.g = guwVar;
        this.h = str;
        this.i = d9x.b;
        this.j = new ArrayList();
        this.k = new ArrayList(list);
        this.m = myh.b(new lju(this, (byte) 29));
    }

    @Override // defpackage.wtw
    public final void A(String str, Long l, y7a y7aVar) {
        t6 t6Var = this.d;
        ArrayList arrayList = this.j;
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
            if (c() && arrayList.size() < t6Var.c) {
                ub2 ub2Var = new ub2(128, (LinkedHashMap) null, 4);
                y7aVar.invoke(ub2Var);
                arrayList.add(new kuw(l.longValue(), ub2Var, str));
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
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
            if (c()) {
                d().B(str, list);
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().D(str, list);
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().F(str, list);
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final List K() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return CollectionsKt.M0(this.j);
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.wtw
    public final auw a() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.g;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.wtw
    public final boolean c() {
        return this.f != bvw.ENDED;
    }

    public final ub2 d() {
        return (ub2) this.m.getValue();
    }

    @Override // defpackage.wtw
    public final void e(k92 k92Var) {
        k92Var.getClass();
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
            if (c() && !(this.i instanceof c9x)) {
                this.i = k92Var;
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final yks f() {
        return (yks) this.e.getValue();
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return sjk.m(d().c);
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final List getLinks() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return CollectionsKt.M0(this.k);
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final String getName() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.h;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final auw getParent() {
        return this.c;
    }

    @Override // defpackage.a1s
    public final k92 getStatus() {
        ReentrantReadWriteLock.ReadLock lock = f().a.readLock();
        lock.lock();
        try {
            return this.i;
        } finally {
            lock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final Long j() {
        return this.l;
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
            if (c()) {
                d().k(d, str);
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().l(str, arrayList);
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().p(str, z);
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.wtw
    public final void r(long j) {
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
            if (this.f == bvw.STARTED) {
                this.f = bvw.ENDING;
                this.l = Long.valueOf(j);
                evw evwVar = this.a;
                if (evwVar != null) {
                    evwVar.b(new y0s(this, (byte) 0));
                }
                this.f = bvw.ENDED;
                if (evwVar != null) {
                    evwVar.c(new y0s(this, (byte) 1));
                }
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().s(str, str2);
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.wtw
    public final void setName(String str) {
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
            if (c()) {
                this.h = str;
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.a1s
    public final long t() {
        return this.b;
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
            if (c()) {
                d().u(j, str);
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.yuw
    public final void v(auw auwVar, y7a y7aVar) {
        ArrayList arrayList = this.k;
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
            if (c() && arrayList.size() < this.d.b) {
                ub2 ub2Var = new ub2(128, (LinkedHashMap) null, 4);
                y7aVar.invoke(ub2Var);
                arrayList.add(new xuw(auwVar, ub2Var, (byte) 1));
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().x(str, bArr);
            }
            Unit unit = Unit.a;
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
            if (c()) {
                d().z(str, kh1Var);
            }
            Unit unit = Unit.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
