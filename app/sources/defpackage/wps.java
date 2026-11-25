package defpackage;

import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wps implements tps {
    public final ips a;
    public final sr1 b;
    public final tfj c;

    public wps(ips ipsVar, sr1 sr1Var, tfj tfjVar) {
        tfjVar.getClass();
        this.a = ipsVar;
        this.b = sr1Var;
        this.c = tfjVar;
    }

    public final qps a(lbt lbtVar) {
        ErrorCollection errors;
        List<Error> errors2;
        Error error;
        UserCollectionResponse userCollectionResponse = (UserCollectionResponse) lbtVar.b;
        boolean zF = Intrinsics.f((userCollectionResponse == null || (errors = userCollectionResponse.getErrors()) == null || (errors2 = errors.getErrors()) == null || (error = (Error) CollectionsKt.firstOrNull(errors2)) == null) ? null : error.getCode(), "4");
        tfj tfjVar = this.c;
        if (zF) {
            tfj.b(tfjVar, "RegisterPurchaseUseCase", "determineErrorTypeOnResponseFailure: AccountCollisionError", null, 12);
            return nps.a;
        }
        tfj.b(tfjVar, "RegisterPurchaseUseCase", "determineErrorTypeOnResponseFailure: GenericServerError", null, 12);
        pbt pbtVar = lbtVar.c;
        return new ops(pbtVar != null ? pbtVar.string() : null);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01d6 A[Catch: all -> 0x0212, TRY_ENTER, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01f8 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0222  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0178 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0180 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0186 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:90:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0197 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x019c A[PHI: r0
  0x019c: PHI (r0v27 wps) = (r0v17 wps), (r0v29 wps), (r0v29 wps) binds: [B:93:0x0195, B:103:0x01c2, B:105:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x019e A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:13:0x003a, B:99:0x01af, B:101:0x01b9, B:113:0x020f, B:102:0x01be, B:109:0x01d6, B:111:0x01e0, B:112:0x01f8, B:104:0x01c4, B:106:0x01ca, B:16:0x0043, B:67:0x0108, B:85:0x0178, B:87:0x0180, B:89:0x0186, B:91:0x018c, B:92:0x0191, B:94:0x0197, B:96:0x019e, B:19:0x004e, B:71:0x011e, B:22:0x0059, B:75:0x0134, B:25:0x0064, B:79:0x0149, B:28:0x006f, B:83:0x0173, B:31:0x0079, B:33:0x0091, B:35:0x0098, B:37:0x009c, B:39:0x00a0, B:41:0x00bd, B:43:0x00c1, B:46:0x00cd, B:48:0x00d2, B:64:0x00f6, B:68:0x010c, B:72:0x0122, B:76:0x0138, B:80:0x014d, B:52:0x00da), top: B:122:0x002b }] */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ac, code lost:
    
        if (r3 == r7) goto L98;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x01f8, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yqr r23, defpackage.kps r24, defpackage.yk6 r25) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wps.b(yqr, kps, yk6):java.lang.Object");
    }
}
