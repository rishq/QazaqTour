package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fzd {
    public static final fzd DETECT_FRAGMENT_REUSE;
    public static final fzd DETECT_FRAGMENT_TAG_USAGE;
    public static final fzd DETECT_RETAIN_INSTANCE_USAGE;
    public static final fzd DETECT_SET_USER_VISIBLE_HINT;
    public static final fzd DETECT_TARGET_FRAGMENT_USAGE;
    public static final fzd DETECT_WRONG_FRAGMENT_CONTAINER;
    public static final fzd DETECT_WRONG_NESTED_HIERARCHY;
    public static final fzd PENALTY_DEATH;
    public static final fzd PENALTY_LOG;
    public static final /* synthetic */ fzd[] b;

    static {
        fzd fzdVar = new fzd("PENALTY_LOG", 0);
        PENALTY_LOG = fzdVar;
        fzd fzdVar2 = new fzd("PENALTY_DEATH", 1);
        PENALTY_DEATH = fzdVar2;
        fzd fzdVar3 = new fzd("DETECT_FRAGMENT_REUSE", 2);
        DETECT_FRAGMENT_REUSE = fzdVar3;
        fzd fzdVar4 = new fzd("DETECT_FRAGMENT_TAG_USAGE", 3);
        DETECT_FRAGMENT_TAG_USAGE = fzdVar4;
        fzd fzdVar5 = new fzd("DETECT_WRONG_NESTED_HIERARCHY", 4);
        DETECT_WRONG_NESTED_HIERARCHY = fzdVar5;
        fzd fzdVar6 = new fzd("DETECT_RETAIN_INSTANCE_USAGE", 5);
        DETECT_RETAIN_INSTANCE_USAGE = fzdVar6;
        fzd fzdVar7 = new fzd("DETECT_SET_USER_VISIBLE_HINT", 6);
        DETECT_SET_USER_VISIBLE_HINT = fzdVar7;
        fzd fzdVar8 = new fzd("DETECT_TARGET_FRAGMENT_USAGE", 7);
        DETECT_TARGET_FRAGMENT_USAGE = fzdVar8;
        fzd fzdVar9 = new fzd("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        DETECT_WRONG_FRAGMENT_CONTAINER = fzdVar9;
        b = new fzd[]{fzdVar, fzdVar2, fzdVar3, fzdVar4, fzdVar5, fzdVar6, fzdVar7, fzdVar8, fzdVar9};
    }

    public static fzd valueOf(String str) {
        return (fzd) Enum.valueOf(fzd.class, str);
    }

    public static fzd[] values() {
        return (fzd[]) b.clone();
    }
}
