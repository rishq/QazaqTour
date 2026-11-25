package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nbh {
    public static final nbh DEPRECATED_LIST_METHODS;
    public static final nbh DROP;
    public static final nbh HIDDEN;
    public static final nbh NOT_CONSIDERED;
    public static final nbh VISIBLE;
    public static final /* synthetic */ nbh[] b;

    static {
        nbh nbhVar = new nbh("HIDDEN", 0);
        HIDDEN = nbhVar;
        nbh nbhVar2 = new nbh("VISIBLE", 1);
        VISIBLE = nbhVar2;
        nbh nbhVar3 = new nbh("DEPRECATED_LIST_METHODS", 2);
        DEPRECATED_LIST_METHODS = nbhVar3;
        nbh nbhVar4 = new nbh("NOT_CONSIDERED", 3);
        NOT_CONSIDERED = nbhVar4;
        nbh nbhVar5 = new nbh("DROP", 4);
        DROP = nbhVar5;
        b = new nbh[]{nbhVar, nbhVar2, nbhVar3, nbhVar4, nbhVar5};
    }

    public static nbh valueOf(String str) {
        return (nbh) Enum.valueOf(nbh.class, str);
    }

    public static nbh[] values() {
        return (nbh[]) b.clone();
    }
}
