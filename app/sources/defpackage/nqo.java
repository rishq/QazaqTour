package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nqo {
    public static final nqo RENDER_OPEN;
    public static final nqo RENDER_OPEN_OVERRIDE;
    public static final nqo RENDER_OVERRIDE;
    public static final /* synthetic */ nqo[] b;

    static {
        nqo nqoVar = new nqo("RENDER_OVERRIDE", 0);
        RENDER_OVERRIDE = nqoVar;
        nqo nqoVar2 = new nqo("RENDER_OPEN", 1);
        RENDER_OPEN = nqoVar2;
        nqo nqoVar3 = new nqo("RENDER_OPEN_OVERRIDE", 2);
        RENDER_OPEN_OVERRIDE = nqoVar3;
        b = new nqo[]{nqoVar, nqoVar2, nqoVar3};
    }

    public static nqo valueOf(String str) {
        return (nqo) Enum.valueOf(nqo.class, str);
    }

    public static nqo[] values() {
        return (nqo[]) b.clone();
    }
}
