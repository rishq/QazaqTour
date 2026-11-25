package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kxy {
    public static final kxy Character;
    public static final kxy Comment;
    public static final kxy Doctype;
    public static final kxy EOF;
    public static final kxy EndTag;
    public static final kxy StartTag;
    public static final /* synthetic */ kxy[] b;

    static {
        kxy kxyVar = new kxy("Doctype", 0);
        Doctype = kxyVar;
        kxy kxyVar2 = new kxy("StartTag", 1);
        StartTag = kxyVar2;
        kxy kxyVar3 = new kxy("EndTag", 2);
        EndTag = kxyVar3;
        kxy kxyVar4 = new kxy("Comment", 3);
        Comment = kxyVar4;
        kxy kxyVar5 = new kxy("Character", 4);
        Character = kxyVar5;
        kxy kxyVar6 = new kxy("EOF", 5);
        EOF = kxyVar6;
        b = new kxy[]{kxyVar, kxyVar2, kxyVar3, kxyVar4, kxyVar5, kxyVar6};
    }

    public static kxy valueOf(String str) {
        return (kxy) Enum.valueOf(kxy.class, str);
    }

    public static kxy[] values() {
        return (kxy[]) b.clone();
    }
}
