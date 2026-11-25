package defpackage;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zjx implements bix {
    public static final zjx CANCELLED;
    public static final /* synthetic */ zjx[] b;

    static {
        zjx zjxVar = new zjx("CANCELLED", 0);
        CANCELLED = zjxVar;
        b = new zjx[]{zjxVar};
    }

    public static boolean cancel(AtomicReference<bix> atomicReference) {
        bix andSet;
        bix bixVar = atomicReference.get();
        zjx zjxVar = CANCELLED;
        if (bixVar == zjxVar || (andSet = atomicReference.getAndSet(zjxVar)) == zjxVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<bix> atomicReference, AtomicLong atomicLong, long j) {
        bix bixVar = atomicReference.get();
        if (bixVar != null) {
            bixVar.request(j);
            return;
        }
        if (validate(j)) {
            isg.o(atomicLong, j);
            bix bixVar2 = atomicReference.get();
            if (bixVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    bixVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<bix> atomicReference, AtomicLong atomicLong, bix bixVar) {
        if (!setOnce(atomicReference, bixVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        bixVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<bix> atomicReference, bix bixVar) {
        bix bixVar2;
        do {
            bixVar2 = atomicReference.get();
            if (bixVar2 == CANCELLED) {
                if (bixVar == null) {
                    return false;
                }
                bixVar.cancel();
                return false;
            }
        } while (!yjx.x(atomicReference, bixVar2, bixVar));
        return true;
    }

    public static void reportMoreProduced(long j) {
        eo1.E(new ProtocolViolationException(d6e.i(j, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        eo1.E(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<bix> atomicReference, bix bixVar) {
        bix bixVar2;
        do {
            bixVar2 = atomicReference.get();
            if (bixVar2 == CANCELLED) {
                if (bixVar == null) {
                    return false;
                }
                bixVar.cancel();
                return false;
            }
        } while (!yjx.x(atomicReference, bixVar2, bixVar));
        if (bixVar2 == null) {
            return true;
        }
        bixVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<bix> atomicReference, bix bixVar) {
        cn1.d0(bixVar, "s is null");
        while (!atomicReference.compareAndSet(null, bixVar)) {
            if (atomicReference.get() != null) {
                bixVar.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                reportSubscriptionSet();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(bix bixVar, bix bixVar2) {
        if (bixVar2 == null) {
            eo1.E(new NullPointerException("next is null"));
            return false;
        }
        if (bixVar == null) {
            return true;
        }
        bixVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    public static zjx valueOf(String str) {
        return (zjx) Enum.valueOf(zjx.class, str);
    }

    public static zjx[] values() {
        return (zjx[]) b.clone();
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        eo1.E(new IllegalArgumentException(d6e.i(j, "n > 0 required but it was ")));
        return false;
    }

    @Override // defpackage.bix
    public void cancel() {
    }

    @Override // defpackage.bix
    public void request(long j) {
    }

    public static boolean setOnce(AtomicReference<bix> atomicReference, bix bixVar, long j) {
        if (!setOnce(atomicReference, bixVar)) {
            return false;
        }
        bixVar.request(j);
        return true;
    }
}
