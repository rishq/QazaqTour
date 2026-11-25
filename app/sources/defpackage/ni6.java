package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ni6 implements cvc {
    public final Uri a;
    public final dbo b;

    public ni6(Uri uri, dbo dboVar) {
        this.a = uri;
        this.b = dboVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    @Override // defpackage.cvc
    public final Object a(Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        dbo dboVar = this.b;
        ContentResolver contentResolver = dboVar.a.getContentResolver();
        Uri uri = this.a;
        if (Intrinsics.f(uri.getAuthority(), "com.android.contacts") && Intrinsics.f(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                wg3.n("Unable to find a contact photo associated with '", uri, "'.");
                return null;
            }
        } else if (Build.VERSION.SDK_INT >= 29 && Intrinsics.f(uri.getAuthority(), LinkHeader.Parameters.Media) && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.f(pathSegments.get(size - 3), ContentType.Audio.TYPE) && Intrinsics.f(pathSegments.get(size - 2), "albums")) {
            dhw dhwVar = dboVar.d;
            ut3 ut3Var = dhwVar.a;
            cg9 cg9Var = ut3Var instanceof cg9 ? (cg9) ut3Var : null;
            if (cg9Var != null) {
                int i = cg9Var.c;
                ut3 ut3Var2 = dhwVar.b;
                cg9 cg9Var2 = ut3Var2 instanceof cg9 ? (cg9) ut3Var2 : null;
                if (cg9Var2 != null) {
                    int i2 = cg9Var2.c;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i, i2));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                wg3.n("Unable to find a music thumbnail associated with '", uri, "'.");
                return null;
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                wg3.n("Unable to open '", uri, "'.");
                return null;
            }
        }
        return new htw(new atw(new j1s(t3o.b(inputStreamOpenInputStream)), new zs4(dboVar.a, (byte) 5), new vg6(uri)), contentResolver.getType(uri), b98.DISK);
    }
}
