package defpackage;

import java.util.logging.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kry implements nj6 {
    public static final kry INSTANCE;
    public static final Logger b;
    public static final ThreadLocal c;
    public static final /* synthetic */ kry[] d;

    static {
        kry kryVar = new kry("INSTANCE", 0);
        INSTANCE = kryVar;
        d = new kry[]{kryVar};
        b = Logger.getLogger(kry.class.getName());
        c = new ThreadLocal();
    }

    public static kry valueOf(String str) {
        return (kry) Enum.valueOf(kry.class, str);
    }

    public static kry[] values() {
        return (kry[]) d.clone();
    }

    public dxu attach(ri6 ri6Var) {
        if (ri6Var == null) {
            return iry.INSTANCE;
        }
        ri6 ri6VarCurrent = current();
        if (ri6Var == ri6VarCurrent) {
            return iry.INSTANCE;
        }
        c.set(ri6Var);
        return new jry(this, ri6VarCurrent, ri6Var);
    }

    @Override // defpackage.nj6
    public ri6 current() {
        return (ri6) c.get();
    }

    @Override // defpackage.nj6
    public /* bridge */ /* synthetic */ ri6 root() {
        return r42.b;
    }
}
