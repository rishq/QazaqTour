package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wt {
    public static final vt Companion;
    public static final wt PHOTO_ITEM_ADD;
    public static final wt PHOTO_ITEM_LOCAL;
    public static final wt PHOTO_ITEM_PLACEHOLDER;
    public static final wt PHOTO_ITEM_REMOTE;
    public static final /* synthetic */ wt[] b;
    public static final /* synthetic */ yra c;

    static {
        wt wtVar = new wt("PHOTO_ITEM_LOCAL", 0);
        PHOTO_ITEM_LOCAL = wtVar;
        wt wtVar2 = new wt("PHOTO_ITEM_ADD", 1);
        PHOTO_ITEM_ADD = wtVar2;
        wt wtVar3 = new wt("PHOTO_ITEM_PLACEHOLDER", 2);
        PHOTO_ITEM_PLACEHOLDER = wtVar3;
        wt wtVar4 = new wt("PHOTO_ITEM_REMOTE", 3);
        PHOTO_ITEM_REMOTE = wtVar4;
        wt[] wtVarArr = {wtVar, wtVar2, wtVar3, wtVar4};
        b = wtVarArr;
        c = new yra(wtVarArr);
        Companion = new vt();
    }

    public static wra getEntries() {
        return c;
    }

    public static wt valueOf(String str) {
        return (wt) Enum.valueOf(wt.class, str);
    }

    public static wt[] values() {
        return (wt[]) b.clone();
    }

    public final int getViewTypeInt() {
        return w52.D(values(), this);
    }
}
