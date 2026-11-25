package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.util.Rational;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.BaseTrailPhotoUploadFragment;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.worker.exception.InsufficientSpaceForDownloadException;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.mapbox.common.HttpHeaders;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.engine.ApplicationEnvironmentBuilder;
import io.ktor.server.engine.CommandLineKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lr implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lr(rb6 rb6Var, ge10 ge10Var, m7h m7hVar, szu szuVar) {
        this.b = (byte) 21;
        this.c = rb6Var;
        this.d = m7hVar;
        this.e = szuVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:102:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:105:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0300 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0312  */
    /* JADX WARN: Code duplicated, block: B:110:0x0316 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0324  */
    /* JADX WARN: Code duplicated, block: B:114:0x0328 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0336  */
    /* JADX WARN: Code duplicated, block: B:119:0x033c A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0353 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x035b  */
    /* JADX WARN: Code duplicated, block: B:126:0x035c  */
    /* JADX WARN: Code duplicated, block: B:127:0x035f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0367  */
    /* JADX WARN: Code duplicated, block: B:131:0x0369 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0378  */
    /* JADX WARN: Code duplicated, block: B:135:0x037a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0396 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03a7 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03b5 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03c3 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x03dd A[Catch: all -> 0x0034, LOOP:2: B:29:0x018f->B:148:0x03dd, LOOP_END, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x040c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x02bc A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02c4 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02cc A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0019, B:4:0x001e, B:6:0x0024, B:9:0x0037, B:10:0x00fa, B:12:0x0100, B:14:0x010e, B:15:0x0116, B:17:0x0120, B:18:0x0128, B:20:0x0132, B:21:0x013a, B:23:0x0144, B:24:0x014c, B:26:0x015e, B:28:0x0171, B:29:0x018f, B:31:0x0195, B:35:0x01ac, B:40:0x01c8, B:45:0x01de, B:50:0x01f0, B:55:0x0204, B:60:0x0218, B:64:0x0251, B:69:0x0261, B:71:0x026d, B:77:0x0287, B:81:0x0299, B:86:0x02ae, B:87:0x02b6, B:89:0x02bc, B:91:0x02c4, B:93:0x02cc, B:103:0x02f6, B:107:0x030c, B:111:0x031e, B:115:0x0330, B:120:0x0345, B:121:0x034d, B:123:0x0353, B:128:0x0361, B:132:0x0372, B:136:0x037e, B:137:0x0385, B:140:0x0396, B:142:0x03a7, B:144:0x03b5, B:146:0x03c3, B:148:0x03dd, B:149:0x040c, B:150:0x0411, B:151:0x0412, B:152:0x0417, B:153:0x0418, B:154:0x041d, B:155:0x041e, B:156:0x0423, B:157:0x0424, B:158:0x0429, B:135:0x037a, B:131:0x0369, B:119:0x033c, B:114:0x0328, B:110:0x0316, B:106:0x0300, B:85:0x02a5, B:80:0x0291, B:63:0x023d, B:59:0x0211, B:54:0x01fd, B:49:0x01e9, B:44:0x01d3, B:39:0x01c1, B:34:0x01a2), top: B:163:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e7  */
    private final Object a(Object obj) throws Exception {
        int i;
        int i2;
        fht fhtVar;
        int i3;
        int i4;
        int i5;
        int i6;
        eht ehtVar;
        int i7;
        int i8;
        ght ghtVar;
        hht hhtVar;
        Object objC;
        List list;
        qjj qjjVar;
        Object objC2;
        List list2;
        Object objC3;
        List list3;
        Object objC4;
        List list4;
        hqt hqtVar;
        Object objC5;
        Integer numValueOf;
        String strQ0;
        Long lValueOf;
        String strQ1;
        String strQ2;
        String strQ3;
        String str = (String) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ab5 ab5Var = (ab5) this.e;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1(str);
        try {
            Iterator it = arrayList.iterator();
            int i9 = 1;
            while (it.hasNext()) {
                ufuVarI1.p(i9, ((Number) it.next()).longValue());
                i9++;
            }
            int iG = syi.G(ufuVarI1, "local_id");
            int iG2 = syi.G(ufuVarI1, "canonical_id");
            int iG3 = syi.G(ufuVarI1, "canonical_trail_id");
            int iG4 = syi.G(ufuVarI1, "created_at");
            int iG5 = syi.G(ufuVarI1, "updated_at");
            int iG6 = syi.G(ufuVarI1, "user_remote_id");
            int iG7 = syi.G(ufuVarI1, "comment");
            int iG8 = syi.G(ufuVarI1, "comment_original");
            int iG9 = syi.G(ufuVarI1, "comment_locale");
            int iG10 = syi.G(ufuVarI1, HttpHeaders.DATE);
            int iG11 = syi.G(ufuVarI1, "rating");
            int iG12 = syi.G(ufuVarI1, "difficulty");
            int iG13 = syi.G(ufuVarI1, "is_first_review");
            int iG14 = syi.G(ufuVarI1, "trail_name");
            int iG15 = syi.G(ufuVarI1, "review_activity_type_name");
            int iG16 = syi.G(ufuVarI1, "review_activity_type_uid");
            int iG17 = syi.G(ufuVarI1, "associated_recording_remote_id");
            int iG18 = syi.G(ufuVarI1, "associated_recording_slug");
            int iG19 = syi.G(ufuVarI1, "associated_recording_name");
            int iG20 = syi.G(ufuVarI1, "associated_recording_content_privacy");
            int iG21 = syi.G(ufuVarI1, "upvote_count");
            int iG22 = syi.G(ufuVarI1, "current_user_vote_type");
            int i10 = iG12;
            qjj qjjVar2 = new qjj((Object) null);
            int i11 = iG11;
            qjj qjjVar3 = new qjj((Object) null);
            int i12 = iG10;
            qjj qjjVar4 = new qjj((Object) null);
            int i13 = iG9;
            qjj qjjVar5 = new qjj((Object) null);
            int i14 = iG8;
            qjj qjjVar6 = new qjj((Object) null);
            int i15 = iG7;
            qjj qjjVar7 = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                iG5 = iG5;
                iG6 = iG6;
                long j = ufuVarI1.getLong(iG);
                if (!qjjVar2.b(j)) {
                    qjjVar2.g(j, new ArrayList());
                }
                long j2 = ufuVarI1.getLong(iG);
                if (!qjjVar3.b(j2)) {
                    qjjVar3.g(j2, new ArrayList());
                }
                long j3 = ufuVarI1.getLong(iG);
                if (!qjjVar4.b(j3)) {
                    qjjVar4.g(j3, new ArrayList());
                }
                long j4 = ufuVarI1.getLong(iG);
                if (!qjjVar5.b(j4)) {
                    qjjVar5.g(j4, new ArrayList());
                }
                qjjVar6.g(ufuVarI1.getLong(iG), null);
                long j5 = ufuVarI1.getLong(iG);
                if (!qjjVar7.b(j5)) {
                    qjjVar7.g(j5, new ArrayList());
                }
            }
            int i16 = iG5;
            int i17 = iG6;
            ufuVarI1.reset();
            ab5Var.o(ofuVar, qjjVar2);
            ab5Var.n(ofuVar, qjjVar3);
            ab5Var.p(ofuVar, qjjVar4);
            ab5Var.q(ofuVar, qjjVar5);
            ab5Var.r(ofuVar, qjjVar6);
            ab5Var.m(ofuVar, qjjVar7);
            ArrayList arrayList2 = new ArrayList();
            while (ufuVarI1.g1()) {
                long j6 = ufuVarI1.getLong(iG);
                Long lValueOf2 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                long j7 = ufuVarI1.getLong(iG3);
                String strQ4 = ufuVarI1.Q0(iG4);
                int i18 = i16;
                String strQ5 = ufuVarI1.isNull(i18) ? null : ufuVarI1.Q0(i18);
                i17 = i17;
                Long lValueOf3 = ufuVarI1.isNull(i17) ? null : Long.valueOf(ufuVarI1.getLong(i17));
                int i19 = i15;
                String strQ6 = ufuVarI1.isNull(i19) ? null : ufuVarI1.Q0(i19);
                int i20 = i14;
                String strQ7 = ufuVarI1.isNull(i20) ? null : ufuVarI1.Q0(i20);
                i16 = i18;
                int i21 = i13;
                String strQ8 = ufuVarI1.isNull(i21) ? null : ufuVarI1.Q0(i21);
                i13 = i21;
                int i22 = i12;
                String strQ9 = ufuVarI1.Q0(i22);
                i12 = i22;
                int i23 = iG3;
                int i24 = i11;
                int i25 = iG2;
                int i26 = (int) ufuVarI1.getLong(i24);
                int i27 = i10;
                Integer numValueOf2 = ufuVarI1.isNull(i27) ? null : Integer.valueOf((int) ufuVarI1.getLong(i27));
                boolean z = ((int) ufuVarI1.getLong(iG13)) != 0;
                int i28 = iG14;
                String strQ10 = ufuVarI1.Q0(i28);
                iG15 = iG15;
                if (ufuVarI1.isNull(iG15)) {
                    i = i24;
                    i2 = iG16;
                    if (ufuVarI1.isNull(i2)) {
                        i2 = i2;
                        i28 = i28;
                        fhtVar = null;
                    }
                    i3 = iG17;
                    if (ufuVarI1.isNull(i3)) {
                        i4 = iG18;
                        if (ufuVarI1.isNull(i4)) {
                            i5 = iG19;
                            if (ufuVarI1.isNull(i5)) {
                                iG13 = iG13;
                                i6 = iG20;
                                if (ufuVarI1.isNull(i6)) {
                                    i3 = i3;
                                    i4 = i4;
                                    i5 = i5;
                                    i6 = i6;
                                    ehtVar = null;
                                } else {
                                    if (ufuVarI1.isNull(i3)) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                    }
                                    if (ufuVarI1.isNull(i4)) {
                                        strQ1 = null;
                                    } else {
                                        strQ1 = ufuVarI1.Q0(i4);
                                    }
                                    if (ufuVarI1.isNull(i5)) {
                                        strQ2 = null;
                                    } else {
                                        strQ2 = ufuVarI1.Q0(i5);
                                    }
                                    if (ufuVarI1.isNull(i6)) {
                                        strQ3 = null;
                                    } else {
                                        strQ3 = ufuVarI1.Q0(i6);
                                    }
                                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                }
                            } else {
                                iG13 = iG13;
                                i6 = iG20;
                                if (ufuVarI1.isNull(i3)) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                }
                                if (ufuVarI1.isNull(i4)) {
                                    strQ1 = null;
                                } else {
                                    strQ1 = ufuVarI1.Q0(i4);
                                }
                                if (ufuVarI1.isNull(i5)) {
                                    strQ2 = null;
                                } else {
                                    strQ2 = ufuVarI1.Q0(i5);
                                }
                                if (ufuVarI1.isNull(i6)) {
                                    strQ3 = null;
                                } else {
                                    strQ3 = ufuVarI1.Q0(i6);
                                }
                                ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                            }
                        }
                        i7 = iG21;
                        if (ufuVarI1.isNull(i7)) {
                            i8 = iG22;
                            if (!ufuVarI1.isNull(i8)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                            objC = qjjVar2.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            iG21 = i7;
                            qjjVar = qjjVar2;
                            objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list2 = (List) objC2;
                            objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                            if (objC3 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list3 = (List) objC3;
                            objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                            if (objC4 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list4 = (List) objC4;
                            hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                            objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                            if (objC5 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                            iG22 = i8;
                            qjjVar2 = qjjVar;
                            iG4 = iG4;
                            iG2 = i25;
                            iG3 = i23;
                            i14 = i20;
                            i11 = i;
                            iG14 = i28;
                            i10 = i27;
                            iG17 = i3;
                            iG18 = i4;
                            iG19 = i5;
                            iG16 = i2;
                            iG20 = i6;
                            i15 = i19;
                        } else {
                            i8 = iG22;
                        }
                        if (ufuVarI1.isNull(i7)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                        }
                        if (ufuVarI1.isNull(i8)) {
                            strQ0 = null;
                        } else {
                            strQ0 = ufuVarI1.Q0(i8);
                        }
                        ghtVar = new ght(numValueOf, strQ0);
                        hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar2.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        qjjVar = qjjVar2;
                        objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list2 = (List) objC2;
                        objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                        if (objC3 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list3 = (List) objC3;
                        objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                        if (objC4 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list4 = (List) objC4;
                        hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                        objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                        if (objC5 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                        iG22 = i8;
                        qjjVar2 = qjjVar;
                        iG4 = iG4;
                        iG2 = i25;
                        iG3 = i23;
                        i14 = i20;
                        i11 = i;
                        iG14 = i28;
                        i10 = i27;
                        iG17 = i3;
                        iG18 = i4;
                        iG19 = i5;
                        iG16 = i2;
                        iG20 = i6;
                        i15 = i19;
                    } else {
                        i4 = iG18;
                    }
                    i5 = iG19;
                    i6 = iG20;
                    if (ufuVarI1.isNull(i3)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                    }
                    if (ufuVarI1.isNull(i4)) {
                        strQ1 = null;
                    } else {
                        strQ1 = ufuVarI1.Q0(i4);
                    }
                    if (ufuVarI1.isNull(i5)) {
                        strQ2 = null;
                    } else {
                        strQ2 = ufuVarI1.Q0(i5);
                    }
                    if (ufuVarI1.isNull(i6)) {
                        strQ3 = null;
                    } else {
                        strQ3 = ufuVarI1.Q0(i6);
                    }
                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                    i7 = iG21;
                    if (ufuVarI1.isNull(i7)) {
                        i8 = iG22;
                        if (!ufuVarI1.isNull(i8)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar2.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        qjjVar = qjjVar2;
                        objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list2 = (List) objC2;
                        objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                        if (objC3 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list3 = (List) objC3;
                        objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                        if (objC4 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list4 = (List) objC4;
                        hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                        objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                        if (objC5 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                        iG22 = i8;
                        qjjVar2 = qjjVar;
                        iG4 = iG4;
                        iG2 = i25;
                        iG3 = i23;
                        i14 = i20;
                        i11 = i;
                        iG14 = i28;
                        i10 = i27;
                        iG17 = i3;
                        iG18 = i4;
                        iG19 = i5;
                        iG16 = i2;
                        iG20 = i6;
                        i15 = i19;
                    } else {
                        i8 = iG22;
                    }
                    if (ufuVarI1.isNull(i7)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                    }
                    if (ufuVarI1.isNull(i8)) {
                        strQ0 = null;
                    } else {
                        strQ0 = ufuVarI1.Q0(i8);
                    }
                    ghtVar = new ght(numValueOf, strQ0);
                    hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar2.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    qjjVar = qjjVar2;
                    objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                    if (objC2 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list2 = (List) objC2;
                    objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                    if (objC3 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list3 = (List) objC3;
                    objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                    if (objC4 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list4 = (List) objC4;
                    hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                    objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                    if (objC5 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                    iG22 = i8;
                    qjjVar2 = qjjVar;
                    iG4 = iG4;
                    iG2 = i25;
                    iG3 = i23;
                    i14 = i20;
                    i11 = i;
                    iG14 = i28;
                    i10 = i27;
                    iG17 = i3;
                    iG18 = i4;
                    iG19 = i5;
                    iG16 = i2;
                    iG20 = i6;
                    i15 = i19;
                } else {
                    i = i24;
                    i2 = iG16;
                }
                fhtVar = new fht(ufuVarI1.isNull(iG15) ? null : ufuVarI1.Q0(iG15), ufuVarI1.isNull(i2) ? null : ufuVarI1.Q0(i2));
                i3 = iG17;
                if (ufuVarI1.isNull(i3)) {
                    i4 = iG18;
                    if (ufuVarI1.isNull(i4)) {
                        i5 = iG19;
                        if (ufuVarI1.isNull(i5)) {
                            iG13 = iG13;
                            i6 = iG20;
                            if (ufuVarI1.isNull(i6)) {
                                if (ufuVarI1.isNull(i3)) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                }
                                if (ufuVarI1.isNull(i4)) {
                                    strQ1 = null;
                                } else {
                                    strQ1 = ufuVarI1.Q0(i4);
                                }
                                if (ufuVarI1.isNull(i5)) {
                                    strQ2 = null;
                                } else {
                                    strQ2 = ufuVarI1.Q0(i5);
                                }
                                if (ufuVarI1.isNull(i6)) {
                                    strQ3 = null;
                                } else {
                                    strQ3 = ufuVarI1.Q0(i6);
                                }
                                ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                            } else {
                                i3 = i3;
                                i4 = i4;
                                i5 = i5;
                                i6 = i6;
                                ehtVar = null;
                            }
                        } else {
                            iG13 = iG13;
                            i6 = iG20;
                            if (ufuVarI1.isNull(i3)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                            }
                            if (ufuVarI1.isNull(i4)) {
                                strQ1 = null;
                            } else {
                                strQ1 = ufuVarI1.Q0(i4);
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ2 = null;
                            } else {
                                strQ2 = ufuVarI1.Q0(i5);
                            }
                            if (ufuVarI1.isNull(i6)) {
                                strQ3 = null;
                            } else {
                                strQ3 = ufuVarI1.Q0(i6);
                            }
                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                        }
                    }
                    i7 = iG21;
                    if (ufuVarI1.isNull(i7)) {
                        i8 = iG22;
                        if (!ufuVarI1.isNull(i8)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar2.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        qjjVar = qjjVar2;
                        objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list2 = (List) objC2;
                        objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                        if (objC3 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list3 = (List) objC3;
                        objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                        if (objC4 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list4 = (List) objC4;
                        hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                        objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                        if (objC5 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                        iG22 = i8;
                        qjjVar2 = qjjVar;
                        iG4 = iG4;
                        iG2 = i25;
                        iG3 = i23;
                        i14 = i20;
                        i11 = i;
                        iG14 = i28;
                        i10 = i27;
                        iG17 = i3;
                        iG18 = i4;
                        iG19 = i5;
                        iG16 = i2;
                        iG20 = i6;
                        i15 = i19;
                    } else {
                        i8 = iG22;
                    }
                    if (ufuVarI1.isNull(i7)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                    }
                    if (ufuVarI1.isNull(i8)) {
                        strQ0 = null;
                    } else {
                        strQ0 = ufuVarI1.Q0(i8);
                    }
                    ghtVar = new ght(numValueOf, strQ0);
                    hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar2.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    qjjVar = qjjVar2;
                    objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                    if (objC2 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list2 = (List) objC2;
                    objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                    if (objC3 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list3 = (List) objC3;
                    objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                    if (objC4 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list4 = (List) objC4;
                    hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                    objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                    if (objC5 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                    iG22 = i8;
                    qjjVar2 = qjjVar;
                    iG4 = iG4;
                    iG2 = i25;
                    iG3 = i23;
                    i14 = i20;
                    i11 = i;
                    iG14 = i28;
                    i10 = i27;
                    iG17 = i3;
                    iG18 = i4;
                    iG19 = i5;
                    iG16 = i2;
                    iG20 = i6;
                    i15 = i19;
                } else {
                    i4 = iG18;
                }
                i5 = iG19;
                i6 = iG20;
                if (ufuVarI1.isNull(i3)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                }
                if (ufuVarI1.isNull(i4)) {
                    strQ1 = null;
                } else {
                    strQ1 = ufuVarI1.Q0(i4);
                }
                if (ufuVarI1.isNull(i5)) {
                    strQ2 = null;
                } else {
                    strQ2 = ufuVarI1.Q0(i5);
                }
                if (ufuVarI1.isNull(i6)) {
                    strQ3 = null;
                } else {
                    strQ3 = ufuVarI1.Q0(i6);
                }
                ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                i7 = iG21;
                if (ufuVarI1.isNull(i7)) {
                    i8 = iG22;
                    if (!ufuVarI1.isNull(i8)) {
                        ghtVar = null;
                    }
                    hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar2.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    qjjVar = qjjVar2;
                    objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                    if (objC2 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list2 = (List) objC2;
                    objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                    if (objC3 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list3 = (List) objC3;
                    objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                    if (objC4 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list4 = (List) objC4;
                    hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                    objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                    if (objC5 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                    iG22 = i8;
                    qjjVar2 = qjjVar;
                    iG4 = iG4;
                    iG2 = i25;
                    iG3 = i23;
                    i14 = i20;
                    i11 = i;
                    iG14 = i28;
                    i10 = i27;
                    iG17 = i3;
                    iG18 = i4;
                    iG19 = i5;
                    iG16 = i2;
                    iG20 = i6;
                    i15 = i19;
                } else {
                    i8 = iG22;
                }
                if (ufuVarI1.isNull(i7)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                }
                if (ufuVarI1.isNull(i8)) {
                    strQ0 = null;
                } else {
                    strQ0 = ufuVarI1.Q0(i8);
                }
                ghtVar = new ght(numValueOf, strQ0);
                hhtVar = new hht(j6, lValueOf2, j7, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i26, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                objC = qjjVar2.c(ufuVarI1.getLong(iG));
                if (objC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list = (List) objC;
                iG21 = i7;
                qjjVar = qjjVar2;
                objC2 = qjjVar3.c(ufuVarI1.getLong(iG));
                if (objC2 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list2 = (List) objC2;
                objC3 = qjjVar4.c(ufuVarI1.getLong(iG));
                if (objC3 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list3 = (List) objC3;
                objC4 = qjjVar5.c(ufuVarI1.getLong(iG));
                if (objC4 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list4 = (List) objC4;
                hqtVar = (hqt) qjjVar6.c(ufuVarI1.getLong(iG));
                objC5 = qjjVar7.c(ufuVarI1.getLong(iG));
                if (objC5 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList2.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                iG22 = i8;
                qjjVar2 = qjjVar;
                iG4 = iG4;
                iG2 = i25;
                iG3 = i23;
                i14 = i20;
                i11 = i;
                iG14 = i28;
                i10 = i27;
                iG17 = i3;
                iG18 = i4;
                iG19 = i5;
                iG16 = i2;
                iG20 = i6;
                i15 = i19;
            }
            ufuVarI1.close();
            return arrayList2;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    private final Object b(Object obj) {
        to6 to6Var = (to6) this.c;
        lf7 lf7Var = (lf7) this.d;
        ln1.f0(to6Var, null, null, new gj7((zyu) this.e, null, (byte) 0), 3);
        lf7Var.c3(((d50) obj).a);
        return Unit.a;
    }

    private final Object c(Object obj) {
        uhl uhlVar = (uhl) this.c;
        Function1 function1 = (Function1) this.d;
        j39 j39Var = (j39) this.e;
        guh guhVar = (guh) obj;
        guhVar.getClass();
        long jV = guhVar.V(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32)) + ((int) (guhVar.g() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
        zfx.b.getClass();
        long jA = z1o.a(fIntBitsToFloat, fIntBitsToFloat2 - j39Var.x0(y29.E));
        uhlVar.setValue(new z1o(jA));
        function1.invoke(new z1o(jA));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x045b  */
    /* JADX WARN: Code duplicated, block: B:131:0x045e  */
    /* JADX WARN: Code duplicated, block: B:134:0x048d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0495  */
    /* JADX WARN: Code duplicated, block: B:140:0x049b  */
    /* JADX WARN: Code duplicated, block: B:144:0x04a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x04a7 A[Catch: all -> 0x04b4, TRY_LEAVE, TryCatch #2 {all -> 0x04b4, blocks: (B:142:0x049f, B:145:0x04a7), top: B:409:0x049f }] */
    /* JADX WARN: Code duplicated, block: B:150:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x04c9 A[Catch: all -> 0x04bf, TryCatch #4 {all -> 0x04bf, blocks: (B:151:0x04bb, B:156:0x04c9, B:159:0x04d3, B:158:0x04d0), top: B:412:0x04a3 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04d0 A[Catch: all -> 0x04bf, TryCatch #4 {all -> 0x04bf, blocks: (B:151:0x04bb, B:156:0x04c9, B:159:0x04d3, B:158:0x04d0), top: B:412:0x04a3 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:323:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:48:0x0193  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        f7w f7wVar;
        y supportFragmentManager;
        y childFragmentManager;
        boolean z;
        qd0 qd0Var;
        uo1 uo1VarC;
        PointF pointF;
        boolean z2;
        boolean z3;
        ujy ujyVar;
        wly wlyVar;
        ujy ujyVar2;
        fwv fwvVar;
        vbh vbhVar;
        vbh vbhVar2;
        yl3 yl3VarR;
        k74 k74Var;
        long jE;
        float fB;
        byte b = 10;
        byte b2 = 2;
        byte b3 = 0;
        final byte b4 = 1;
        switch (this.b) {
            case 0:
                Map map = (Map) this.c;
                d7w d7wVar = (d7w) this.d;
                ks ksVar = (ks) this.e;
                w6w w6wVar = (w6w) obj;
                w6wVar.getClass();
                xto xtoVar = (xto) map.get(d7wVar.a);
                return (xtoVar == null || (f7wVar = xtoVar.e) == null) ? w6wVar.a(ksVar.g()) : f7wVar;
            case 1:
                ook ookVar = (ook) this.c;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
                Function1 function1 = (Function1) this.e;
                f7w f7wVar2 = (f7w) obj;
                f7wVar2.getClass();
                jdq jdqVar = (jdq) linkedHashMap.get(f7wVar2);
                return new fp9(ookVar.p0(jdqVar != null ? jdqVar.c : 0) + ((fp9) function1.invoke(f7wVar2)).b);
            case 2:
                bs bsVar = (bs) this.c;
                f8v f8vVar = (f8v) this.d;
                uhl uhlVar = (uhl) this.e;
                ((gj9) obj).getClass();
                return new as(bsVar, f8vVar, uhlVar, (byte) 0);
            case 3:
                Function1 function2 = (Function1) this.c;
                Fragment fragment = (Fragment) this.d;
                Context context = (Context) this.e;
                View view = (View) obj;
                Object tag = view.getTag(R.id.binding_reference);
                tag.getClass();
                function2.invoke((dj20) tag);
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                        q qVar = context instanceof q ? (q) context : null;
                        supportFragmentManager = qVar != null ? qVar.getSupportFragmentManager() : null;
                    } else {
                        supportFragmentManager = childFragmentManager;
                    }
                    uwm.o(viewGroup, new w1(supportFragmentManager, HttpConstants.CR));
                }
                return Unit.a;
            case 4:
                uhl uhlVar2 = (uhl) this.c;
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.d;
                uhl uhlVar3 = (uhl) this.e;
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                uhlVar2.setValue(Boolean.TRUE);
                return new tw1(r8iVar, snapshotStateList, uhlVar2, uhlVar3);
            case 5:
                final b42 b42Var = (b42) this.c;
                final u22 u22Var = (u22) this.d;
                final ahz ahzVar = (ahz) this.e;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                b42Var.getClass();
                u22Var.getClass();
                ahzVar.getClass();
                uq50.t(vnlVar, "area_trail_list", null, null, null, null, null, new gh5(true, 1968971331, new a4e() { // from class: c32
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b5 = b4;
                        rk5 rk5Var = (rk5) obj4;
                        ((Integer) obj5).intValue();
                        ((ic1) obj2).getClass();
                        ((nml) obj3).getClass();
                        switch (b5) {
                            case 0:
                                v5g.c(b42Var, u22Var, ahzVar, rk5Var, 0);
                                break;
                            default:
                                d0f.d(b42Var, u22Var, ahzVar, rk5Var, 0);
                                break;
                        }
                        return Unit.a;
                    }
                }), 254);
                final byte b5 = 0;
                uq50.t(vnlVar, "area_trail_list_search", null, null, null, null, null, new gh5(true, -1861875253, new a4e() { // from class: c32
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b6 = b5;
                        rk5 rk5Var = (rk5) obj4;
                        ((Integer) obj5).intValue();
                        ((ic1) obj2).getClass();
                        ((nml) obj3).getClass();
                        switch (b6) {
                            case 0:
                                v5g.c(b42Var, u22Var, ahzVar, rk5Var, 0);
                                break;
                            default:
                                d0f.d(b42Var, u22Var, ahzVar, rk5Var, 0);
                                break;
                        }
                        return Unit.a;
                    }
                }), 254);
                return Unit.a;
            case 6:
                alf alfVar = (alf) this.c;
                Function0 function0 = (Function0) this.d;
                uhl uhlVar4 = (uhl) this.e;
                eny enyVar = (eny) obj;
                enyVar.getClass();
                if ((alfVar instanceof zkf) && enyVar.b.c) {
                    function0.invoke();
                } else {
                    uhlVar4.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 7:
                e23 e23Var = (e23) this.c;
                hn hnVar = e23Var.b;
                yrj yrjVar = (yrj) this.d;
                ae0 ae0Var = (ae0) this.e;
                b40 b40Var = (b40) obj;
                s9 s9Var = e23Var.k;
                mk1 mk1Var = e23Var.a;
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                if (ws10Var.t()) {
                    long jP = ws10Var.p();
                    wq10 user = b40Var.getUser();
                    if (jP == (user != null ? user.getRemoteId() : 0L)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                boolean zF = Intrinsics.f(b40Var.getPresentationType(), "track");
                hz0 hz0Var = e23Var.e;
                long j = yrjVar.a;
                if (zF) {
                    String strValueOf = String.valueOf(j);
                    a23 a23Var = mk1Var instanceof a23 ? (a23) mk1Var : null;
                    hz0Var.b(new bf(ae0Var, strValueOf, (a23Var == null || (uo1VarC = a23Var.c()) == null) ? null : uo1VarC.getAnalyticsId(), 12));
                    mk1Var.getClass();
                    z13 z13Var = (z13) mk1Var;
                    if (z) {
                        z13Var.E(b40Var.getLocalId(), sgm.MAP_CARD);
                    } else {
                        z13Var.F(b40Var.getRemoteId(), sgm.MAP_CARD);
                    }
                } else {
                    hz0Var.b(ae0Var == ae0.CustomRouteSavedList ? new trj(2, Long.valueOf(j), null) : new trj(1, null, String.valueOf(j)));
                    s7s s7sVar = e23Var.i;
                    long remoteId = b40Var.getRemoteId();
                    sgm sgmVar = sgm.MAP_CARD;
                    r7s r7sVar = (r7s) s7sVar;
                    r7sVar.getClass();
                    sgmVar.getClass();
                    oo3.S(h.b, new ji1((Object) r7sVar, remoteId, (Object) sgmVar, (Continuation) null, (byte) 19)).l(e23Var.g).i();
                    mm0 mm0Var = b40Var.isCustomRoute() ? mm0.CustomRoute : mm0.Unknown;
                    if (b40Var.getRoutes().isEmpty()) {
                        ((in) hnVar).getClass();
                        mk1Var.getClass();
                        mm0Var.getClass();
                        gn.g(mk1Var, mm0Var, null, null, SyslogConstants.LOG_CLOCK);
                    } else {
                        wq10 user2 = b40Var.getUser();
                        if (user2 != null) {
                            long remoteId2 = user2.getRemoteId();
                            ws10 ws10Var2 = s9Var.a.k;
                            ws10Var2.getClass();
                            if (remoteId2 == ws10Var2.p()) {
                                qd0Var = qd0.SavedTab;
                            } else {
                                qd0Var = qd0.ThirdPartyProfile;
                            }
                        } else {
                            qd0Var = qd0.ThirdPartyProfile;
                        }
                        Long lValueOf = Long.valueOf(b40Var.getLocalId());
                        Long lValueOf2 = Long.valueOf(b40Var.getRemoteId());
                        v77 v77Var = v77.Default;
                        ((in) hnVar).getClass();
                        mk1Var.getClass();
                        qd0Var.getClass();
                        v77Var.getClass();
                        int i = CustomRouteDetailsActivity.z;
                        mk1Var.startActivity(sx5.q(mk1Var, lValueOf, lValueOf2, qd0Var, v77Var));
                    }
                }
                return Unit.a;
            case 8:
                String str = (String) this.c;
                i60 i60Var = (i60) this.d;
                String str2 = (String) this.e;
                File file = (File) obj;
                file.getClass();
                File file2 = new File(file, oie.H(str));
                String absolutePath = file2.getAbsolutePath();
                vf3 vf3Var = new vf3(new e30(file2, absolutePath, b2), b2);
                ddw<String> ddwVarA = ((a7g) ((v2y) i60Var.c).getValue()).a(str, str2);
                pe peVar = new pe(new o1(file2, absolutePath, (byte) 20), (byte) 18);
                ddwVarA.getClass();
                return qgn.k(vf3Var, new bfw(ddwVarA, peVar, b4).m());
            case 9:
                BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment = (BaseTrailPhotoUploadFragment) this.c;
                Uri uri = (Uri) this.d;
                y60 y60Var = ((t60) this.e).f;
                Long l = (Long) obj;
                tuc tucVar = baseTrailPhotoUploadFragment.s;
                if (tucVar == null) {
                    Intrinsics.l("photoPickedLogger");
                    throw null;
                }
                tucVar.M(uri, kbq.Trail);
                l.getClass();
                long jLongValue = l.longValue();
                baseTrailPhotoUploadFragment.i = jLongValue;
                if (jLongValue <= 0) {
                    gow.n(baseTrailPhotoUploadFragment.requireView(), R.string.message_cannot_upload_photo, 0).k();
                } else {
                    File fileB = w7.b(BasePhotoUploadFragment.a0(jLongValue, y60Var.a, "trail"), uri, baseTrailPhotoUploadFragment.getActivity(), null);
                    if (fileB != null) {
                        tfj.i(baseTrailPhotoUploadFragment.getTelemetry().a(), "BaseTrailPhotoUploadFragment", rr4.l("BasePhotoUploadFragment imageFilePath returned from uri, processing:", fileB.getAbsolutePath()), null, 12);
                        z63 z63Var = baseTrailPhotoUploadFragment.m;
                        if (z63Var == null) {
                            Intrinsics.l("dataManager");
                            throw null;
                        }
                        ((v78) z63Var).U(baseTrailPhotoUploadFragment.i, fileB.getAbsolutePath());
                        baseTrailPhotoUploadFragment.h0(y60Var.b);
                    } else {
                        tfj.k(baseTrailPhotoUploadFragment.getTelemetry().a(), "BaseTrailPhotoUploadFragment", "can't process photo, imageFile not found", null, null, null, 28);
                    }
                }
                return Unit.a;
            case 10:
                BaseTrailPhotoUploadFragment baseTrailPhotoUploadFragment2 = (BaseTrailPhotoUploadFragment) this.c;
                y60 y60Var2 = ((t60) this.d).f;
                File file3 = (File) this.e;
                Long l2 = (Long) obj;
                l2.getClass();
                long jLongValue2 = l2.longValue();
                baseTrailPhotoUploadFragment2.i = jLongValue2;
                if (jLongValue2 <= 0) {
                    gow.n(baseTrailPhotoUploadFragment2.requireView(), R.string.message_cannot_upload_photo, 0).k();
                } else {
                    String strA0 = BasePhotoUploadFragment.a0(jLongValue2, y60Var2.a, "trail");
                    try {
                        q qVarRequireActivity = baseTrailPhotoUploadFragment2.requireActivity();
                        qVarRequireActivity.getClass();
                        File fileE = w7.e(qVarRequireActivity, strA0, null);
                        if (fileE != null) {
                            file3.renameTo(fileE);
                            break;
                        } else {
                            fileE = null;
                        }
                        if (fileE != null) {
                            z63 z63Var2 = baseTrailPhotoUploadFragment2.m;
                            if (z63Var2 == null) {
                                Intrinsics.l("dataManager");
                                throw null;
                            }
                            ((v78) z63Var2).U(baseTrailPhotoUploadFragment2.i, fileE.getAbsolutePath());
                            baseTrailPhotoUploadFragment2.h0(y60Var2.b);
                        }
                        return fileE;
                    } catch (IOException e) {
                        tfj.k(baseTrailPhotoUploadFragment2.getTelemetry().a(), "BaseTrailPhotoUploadFragment", "Error, unable to rename temp camera file", e, null, null, 24);
                        gow.n(baseTrailPhotoUploadFragment2.requireView(), R.string.message_cannot_upload_photo, 0).k();
                    }
                }
                return null;
            case 11:
                ca10 ca10Var = (ca10) this.c;
                Function2 function3 = (Function2) this.d;
                uhl uhlVar5 = (uhl) this.e;
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue() || ca10Var.c == da10.Low) {
                    function3.invoke(ca10Var.a, bool);
                } else {
                    uhlVar5.setValue(ca10Var);
                }
                return Unit.a;
            case 12:
                zk60 zk60Var = (zk60) this.c;
                nsa nsaVar = (nsa) this.d;
                lsa lsaVar = (lsa) this.e;
                OutputStream outputStream = (OutputStream) obj;
                outputStream.getClass();
                t7a t7aVar = (t7a) zk60Var.c;
                hsa hsaVar = isa.Companion;
                uej uejVar = new uej(null);
                hsaVar.getClass();
                isa isaVar = new isa(nsaVar, lsaVar, "0.1.0", "logs", uejVar);
                mgh mghVar = KTypeProjection.c;
                fgh fghVarB = tos.b(uej.class);
                mghVar.getClass();
                t7aVar.b(isaVar, jq6.h0(tos.c(isa.class, mgh.a(fghVarB))), outputStream);
                return Unit.a;
            case 13:
                h44 h44Var = (h44) this.c;
                uhl uhlVar6 = (uhl) this.d;
                uhl uhlVar7 = (uhl) this.e;
                z1o z1oVar = (z1o) obj;
                i3l meteringPointFactory = h44Var.b.getMeteringPointFactory();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (z1oVar.a >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (z1oVar.a & 4294967295L));
                meteringPointFactory.getClass();
                w4r w4rVar = (w4r) meteringPointFactory;
                float[] fArr = {fIntBitsToFloat, fIntBitsToFloat2};
                synchronized (w4rVar) {
                    try {
                        Matrix matrix = w4rVar.d;
                        if (matrix == null) {
                            pointF = w4r.e;
                        } else {
                            matrix.mapPoints(fArr);
                            pointF = new PointF(fArr[0], fArr[1]);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                float f = pointF.x;
                float f2 = pointF.y;
                Rational rational = meteringPointFactory.a;
                h3l h3lVar = new h3l();
                h3lVar.a = f;
                h3lVar.b = f2;
                h3lVar.c = rational;
                emd emdVar = new emd(new emd(h3lVar));
                uhlVar6.setValue(new Pair(Boolean.TRUE, new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (z1oVar.a >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (z1oVar.a & 4294967295L)))) & 4294967295L))));
                o24 o24Var = (o24) uhlVar7.getValue();
                if (o24Var != null) {
                    o24Var.i(emdVar);
                }
                return Unit.a;
            case 14:
                List list = (List) this.c;
                to6 to6Var = (to6) this.d;
                uhl uhlVar8 = (uhl) this.e;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0iVar.f(list.size(), null, new sk(list, (byte) 5), new gh5(true, 2039820996, new f64(list, to6Var, list, uhlVar8)));
                return Unit.a;
            case 15:
                jl4 jl4Var = (jl4) this.c;
                jl4 jl4Var2 = (jl4) this.d;
                Function1 function4 = (Function1) this.e;
                ((Boolean) obj).booleanValue();
                if (Intrinsics.f(jl4Var, jl4Var2)) {
                    function4.invoke(null);
                } else {
                    function4.invoke(jl4Var2);
                }
                return Unit.a;
            case 16:
                bgg bggVar = (bgg) this.c;
                Function1 function5 = (Function1) this.d;
                jl4 jl4Var3 = (jl4) this.e;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(bggVar);
                if (zBooleanValue) {
                    linkedHashSetP0.add(jl4Var3);
                } else {
                    linkedHashSetP0.remove(jl4Var3);
                }
                function5.invoke(CollectionsKt.M0(linkedHashSetP0));
                return Unit.a;
            case 17:
                m4f m4fVar = (m4f) this.c;
                xq4 xq4Var = (xq4) this.d;
                tl5 tl5Var = (tl5) this.e;
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fX0 = yr9Var.x0(xq4Var.r);
                o4f o4fVar = m4fVar.a;
                if (o4fVar.O() != fX0) {
                    o4fVar.A(fX0);
                    m4fVar.g = true;
                    m4fVar.a();
                }
                long j2 = xq4Var.t;
                long jM = o4fVar.m();
                int i2 = vz4.k;
                if (!l610.a(j2, jM)) {
                    o4fVar.o(j2);
                }
                long j3 = xq4Var.u;
                if (!l610.a(j3, o4fVar.n())) {
                    o4fVar.t(j3);
                }
                if (tl5Var != null) {
                    nb4 nb4Var = new nb4((Object) xq4Var, (Object) m4fVar, (byte) 4);
                    m4f m4fVar2 = tl5Var.q;
                    if (m4fVar2 == null) {
                        Intrinsics.l("compositingLayer");
                        throw null;
                    }
                    long j4 = tl5Var.s;
                    yr9Var.l(tl5Var.r, m4fVar2, new bz0(j4, nb4Var, b2));
                    float f3 = -Float.intBitsToFloat((int) (j4 >> 32));
                    float f4 = -Float.intBitsToFloat((int) (j4 & 4294967295L));
                    ((s0f) yr9Var.B0().b).C(f3, f4);
                    try {
                        khg.e0(yr9Var, m4fVar2);
                        ((s0f) yr9Var.B0().b).C(-f3, -f4);
                    } catch (Throwable th2) {
                        ((s0f) yr9Var.B0().b).C(-f3, -f4);
                        throw th2;
                    }
                } else {
                    xq4Var.f1(yr9Var, m4fVar);
                }
                xq4Var.x = xq4Var.r;
                xq4Var.y = xq4Var.t;
                xq4Var.z = xq4Var.u;
                return Unit.a;
            case 18:
                return CommandLineKt.CommandLineConfig$lambda$1((Logger) this.c, (String[]) this.d, (ApplicationConfig) this.e, (ApplicationEnvironmentBuilder) obj);
            case 19:
                return a(obj);
            case 20:
                eaz eazVar = (eaz) this.c;
                ruw ruwVar = (ruw) this.d;
                ivw ivwVar = (ivw) this.e;
                ofy ofyVar = (ofy) obj;
                ofyVar.getClass();
                ofyVar.o().g(eazVar, ruwVar, ivwVar);
                return Unit.a;
            case 21:
                rb6 rb6Var = (rb6) this.c;
                m7h m7hVar = (m7h) this.d;
                szu szuVar = (szu) this.e;
                float fFloatValue = ((Float) obj).floatValue();
                float f5 = rb6Var.r ? 1.0f : -1.0f;
                uzu uzuVar = rb6Var.q;
                long jE2 = uzuVar.e(uzuVar.h(f5 * fFloatValue));
                uzu uzuVar2 = szuVar.a;
                float fG = uzuVar.g(uzuVar.e(uzuVar2.c(uzuVar2.k, jE2, 1))) * f5;
                if (Math.abs(fG) < Math.abs(fFloatValue)) {
                    cn3.x(m7hVar, "Scroll animation cancelled because scroll was not consumed (" + fG + " < " + fFloatValue + CoreConstants.RIGHT_PARENTHESIS_CHAR, null);
                }
                return Unit.a;
            case 22:
                ContentListFragment contentListFragment = (ContentListFragment) this.c;
                b8v b8vVar = (b8v) this.d;
                ArrayList arrayList = ((b8v) this.e).d;
                q2t q2tVar = (q2t) obj;
                pw5 pw5Var = ContentListFragment.i1;
                q2tVar.getClass();
                if (q2tVar instanceof o2t) {
                    Pair pair = (Pair) CollectionsKt.f0(((o2t) q2tVar).a);
                    if (pair == null) {
                        return Unit.a;
                    }
                    Object obj2 = pair.c;
                    Number number = (Number) pair.b;
                    ub3 ub3VarF = yg8.F(number.intValue(), contentListFragment.a0().b);
                    ub3VarF.getClass();
                    Number number2 = (Number) obj2;
                    ub3 ub3VarF2 = yg8.F(number2.intValue(), contentListFragment.a0().b);
                    ub3VarF2.getClass();
                    ArrayList arrayList2 = new ArrayList(b8vVar.d);
                    int iIndexOf = arrayList2.indexOf(ub3VarF2);
                    arrayList2.remove(ub3VarF);
                    if (iIndexOf == -1) {
                        iIndexOf = number2.intValue() < number.intValue() ? 0 : arrayList2.size() - 1;
                    }
                    arrayList2.add(iIndexOf, ub3VarF);
                    b8vVar.x(arrayList2, true);
                } else {
                    if (!(q2tVar instanceof p2t)) {
                        k530.a();
                        return null;
                    }
                    List<Pair> list2 = ((p2t) q2tVar).a;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                    for (Pair pair2 : list2) {
                        int iIntValue = ((Number) pair2.b).intValue() - new ArrayList(arrayList).size();
                        int iIntValue2 = ((Number) pair2.c).intValue() - new ArrayList(arrayList).size();
                        if (iIntValue2 < 0) {
                            iIntValue2 = 0;
                        }
                        arrayList3.add(new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
                    }
                    re6 re6VarG0 = contentListFragment.g0();
                    ln1.f0(a930.G(re6VarG0), null, null, new l26(re6VarG0, arrayList3, (Continuation) null, b), 3);
                }
                return Unit.a;
            case 23:
                jy9 jy9Var = jy9.I;
                x5i x5iVar = (x5i) this.c;
                vly vlyVar = (vly) this.d;
                e2o e2oVar = (e2o) this.e;
                yr9 yr9Var2 = (yr9) obj;
                fny fnyVarH = x5iVar.h();
                if (fnyVarH != null) {
                    k74 k74VarK = yr9Var2.B0().k();
                    long jL = x5iVar.l();
                    long jA = x5iVar.a();
                    eny enyVar2 = fnyVarH.a;
                    tel telVar = enyVar2.b;
                    dny dnyVar = enyVar2.a;
                    o71 o71Var = x5iVar.y;
                    long j5 = x5iVar.z;
                    try {
                        try {
                            if (tny.c(jL)) {
                                if (tny.c(jA)) {
                                    z2 = false;
                                    if (!tny.c(vlyVar.b)) {
                                        o71Var.e(j5);
                                        long j6 = vlyVar.b;
                                        int iE = e2oVar.e(tny.f(j6));
                                        int iE2 = e2oVar.e(tny.e(j6));
                                        if (iE != iE2) {
                                            k74VarK.p(enyVar2.j(iE, iE2), o71Var);
                                        }
                                    }
                                } else {
                                    long jB = dnyVar.b.b();
                                    vz4 vz4Var = new vz4(jB);
                                    if (jB == 16) {
                                        vz4Var = null;
                                    }
                                    long j7 = vz4Var != null ? vz4Var.a : vz4.b;
                                    o71Var.e(vz4.c(j7, vz4.d(j7) * 0.2f));
                                    int iE3 = e2oVar.e(tny.f(jA));
                                    int iE4 = e2oVar.e(tny.e(jA));
                                    if (iE3 != iE4) {
                                        k74VarK.p(enyVar2.j(iE3, iE4), o71Var);
                                    }
                                }
                                if (enyVar2.e() || dnyVar.f == 3) {
                                    z3 = z2;
                                } else {
                                    z3 = true;
                                }
                                if (z3) {
                                    long j8 = enyVar2.c;
                                    zis zisVarE = cn1.e(0L, (((long) Float.floatToRawIntBits((int) (j8 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j8 >> 32))) << 32));
                                    k74VarK.q();
                                    k74.u(k74VarK, zisVarE);
                                }
                                nvw nvwVar = dnyVar.b.a;
                                ujyVar = nvwVar.m;
                                wlyVar = nvwVar.a;
                                if (ujyVar == null) {
                                    ujyVar = ujy.b;
                                }
                                ujyVar2 = ujyVar;
                                fwvVar = nvwVar.n;
                                if (fwvVar == null) {
                                    fwvVar = fwv.d;
                                }
                                vbhVar = nvwVar.o;
                                if (vbhVar == null) {
                                    vbhVar = cyc.g;
                                }
                                vbhVar2 = vbhVar;
                                yl3VarR = wlyVar.r();
                                if (yl3VarR != null) {
                                    if (wlyVar != jy9Var) {
                                        fB = wlyVar.b();
                                    } else {
                                        fB = 1.0f;
                                    }
                                    k74Var = k74VarK;
                                    v5g.G(telVar, k74Var, yl3VarR, fB, fwvVar, ujyVar2, vbhVar2);
                                } else {
                                    fwv fwvVar2 = fwvVar;
                                    k74Var = k74VarK;
                                    if (wlyVar != jy9Var) {
                                        jE = wlyVar.e();
                                    } else {
                                        jE = vz4.b;
                                    }
                                    telVar.i(k74Var, jE, fwvVar2, ujyVar2, vbhVar2);
                                }
                                if (z3) {
                                    k74Var.i();
                                }
                            } else {
                                o71Var.e(j5);
                                int iE5 = e2oVar.e(tny.f(jL));
                                int iE6 = e2oVar.e(tny.e(jL));
                                if (iE5 != iE6) {
                                    k74VarK.p(enyVar2.j(iE5, iE6), o71Var);
                                }
                            }
                            if (yl3VarR != null) {
                                if (wlyVar != jy9Var) {
                                    fB = wlyVar.b();
                                } else {
                                    fB = 1.0f;
                                }
                                k74Var = k74VarK;
                                v5g.G(telVar, k74Var, yl3VarR, fB, fwvVar, ujyVar2, vbhVar2);
                            } else {
                                fwv fwvVar3 = fwvVar;
                                k74Var = k74VarK;
                                if (wlyVar != jy9Var) {
                                    jE = wlyVar.e();
                                } else {
                                    jE = vz4.b;
                                }
                                telVar.i(k74Var, jE, fwvVar3, ujyVar2, vbhVar2);
                            }
                            if (z3) {
                                k74Var.i();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (z3) {
                                k74VarK.i();
                            }
                            throw th;
                        }
                        yl3VarR = wlyVar.r();
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    z2 = false;
                    if (enyVar2.e()) {
                        z3 = z2;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        long j9 = enyVar2.c;
                        zis zisVarE2 = cn1.e(0L, (((long) Float.floatToRawIntBits((int) (j9 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j9 >> 32))) << 32));
                        k74VarK.q();
                        k74.u(k74VarK, zisVarE2);
                    }
                    nvw nvwVar2 = dnyVar.b.a;
                    ujyVar = nvwVar2.m;
                    wlyVar = nvwVar2.a;
                    if (ujyVar == null) {
                        ujyVar = ujy.b;
                    }
                    ujyVar2 = ujyVar;
                    fwvVar = nvwVar2.n;
                    if (fwvVar == null) {
                        fwvVar = fwv.d;
                    }
                    vbhVar = nvwVar2.o;
                    if (vbhVar == null) {
                        vbhVar = cyc.g;
                    }
                    vbhVar2 = vbhVar;
                }
                return Unit.a;
            case 24:
                du6 du6Var = (du6) this.c;
                ck0 ck0Var = (ck0) this.d;
                a aVar = (a) this.e;
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                ss6 ss6Var = du6Var.d;
                ck0Var.getClass();
                ss6Var.a(new jei(null, ck0Var, fy10Var.getRemoteId(), ik0.CustomList, null, null));
                return new zmk(ddw.f(fy10Var), du6Var.h.j(new PrivacyPreferenceType.List(fy10Var.getLocalId()), aVar), b2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                du6 du6Var2 = (du6) this.c;
                PrivacyPreferenceType privacyPreferenceType = (PrivacyPreferenceType) this.d;
                a aVar2 = (a) this.e;
                Pair pair3 = (Pair) obj;
                pair3.getClass();
                h220 h220Var = (h220) pair3.b;
                Object obj3 = pair3.c;
                obj3.getClass();
                return new zmk(ddw.f(new Pair(h220Var, (fy10) obj3)), du6Var2.h.j(privacyPreferenceType, aVar2), b2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mq50 mq50Var = (mq50) this.c;
                String str3 = (String) this.d;
                ku6 ku6Var = (ku6) this.e;
                Long l3 = (Long) obj;
                l3.getClass();
                vsy vsyVar = (vsy) mq50Var.c;
                wvh wvhVar = vsyVar.b;
                boolean z4 = vsyVar.c;
                Resources resources = vsyVar.a;
                str3.getClass();
                LinkedHashMap linkedHashMap2 = vsyVar.d;
                ts3 a30Var = (ts3) linkedHashMap2.get(str3);
                if (a30Var == null) {
                    switch (str3.hashCode()) {
                        case -1345696569:
                            if (str3.equals("satellite_vector")) {
                                String str4 = y7v.a;
                                Object obj4 = wvhVar.get();
                                obj4.getClass();
                                resources.getClass();
                                str4.getClass();
                                a30Var = new a30(resources, str4, z4, (byte) 2);
                            }
                            break;
                        case -1131024536:
                            if (str3.equals("topo_vector")) {
                                a30Var = new nv3((byte) 0);
                            }
                            break;
                        case -1024047978:
                            if (str3.equals("worldtopo_vector")) {
                                a30Var = new nv3((byte) 3);
                            }
                            break;
                        case -306646231:
                            if (str3.equals("ocm_vector")) {
                                a30Var = new nv3((byte) 1);
                            }
                            break;
                        case 510938126:
                            if (str3.equals("alltrails")) {
                                String str5 = y7v.a;
                                Object obj5 = wvhVar.get();
                                obj5.getClass();
                                resources.getClass();
                                str5.getClass();
                                a30Var = new a30(resources, str5, z4, (byte) 0);
                            }
                            break;
                        case 531968024:
                            if (str3.equals("alltrailsv2_vector")) {
                                String str6 = y7v.a;
                                Object obj6 = wvhVar.get();
                                obj6.getClass();
                                resources.getClass();
                                str6.getClass();
                                a30Var = new a30(resources, str6, z4, (byte) 0);
                            }
                            break;
                        case 838853433:
                            if (str3.equals("osm_vector")) {
                                a30Var = new nv3((byte) 2);
                            }
                            break;
                        case 1779052811:
                            if (str3.equals("worldparks_vector")) {
                                String str7 = y7v.a;
                                Object obj7 = wvhVar.get();
                                obj7.getClass();
                                resources.getClass();
                                str7.getClass();
                                a30Var = new a30(resources, str7, z4, (byte) 3);
                            }
                            break;
                        case 1813846850:
                            if (str3.equals("road_vector")) {
                                String str8 = y7v.a;
                                Object obj8 = wvhVar.get();
                                obj8.getClass();
                                resources.getClass();
                                str8.getClass();
                                a30Var = new a30(resources, str8, z4, (byte) 1);
                            }
                            break;
                    }
                    if (a30Var != null) {
                        linkedHashMap2.put(str3, a30Var);
                    }
                }
                if (a30Var == null) {
                    String str9 = "No tile provider found for layer: " + str3 + ". See AlltrailsMapLayerKeys for options.";
                    y.c("CreateNewMapDownload", str9, true);
                    wg3.l(str9);
                    return null;
                }
                long jA2 = a30Var.a() * 20000;
                if (jA2 <= l3.longValue()) {
                    return he5.b;
                }
                long jLongValue3 = l3.longValue();
                ku6Var.getClass();
                String strZ = s39.z("Map Layer Download Failed");
                HashMap map2 = new HashMap();
                String strK = fbu.k("cause", map2, "insufficient space", strZ);
                HashMap map3 = !map2.isEmpty() ? new HashMap(map2) : null;
                if (map3 == null) {
                    map3 = new HashMap();
                }
                map3.put(s39.z("layer"), str3);
                String strZ2 = s39.z(strK);
                HashMap map4 = !map3.isEmpty() ? new HashMap(map3) : null;
                String strValueOf2 = String.valueOf(ku6Var.b());
                if (map4 == null) {
                    map4 = new HashMap();
                }
                map4.put(s39.z("mapId"), strValueOf2);
                String strZ3 = s39.z(strZ2);
                HashMap map5 = !map4.isEmpty() ? new HashMap(map4) : null;
                String strValueOf3 = String.valueOf(ku6Var.c());
                if (map5 == null) {
                    map5 = new HashMap();
                }
                map5.put(s39.z("mapLocalId"), strValueOf3);
                uq50.e0(new s39(strZ3, map5).V("estimatedSpace", String.valueOf(jA2)).V("availableSpace", String.valueOf(jLongValue3)).V("userId", String.valueOf(((hm2) mq50Var.d).k.p())));
                y.e("CreateNewMapDownload", "Insufficient space for download: " + l3 + " < " + jA2);
                return new ie5(new InsufficientSpaceForDownloadException(l3.longValue(), jA2), b3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return b(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return c(obj);
            default:
                lc8 lc8Var = (lc8) this.c;
                fc8 fc8Var = (fc8) this.d;
                List list3 = (List) this.e;
                ((ofu) obj).getClass();
                list3.getClass();
                lc8Var.c(fc8Var);
                long j10 = fc8Var.a;
                bvt bvtVar = lc8Var.a;
                List list4 = (List) khg.x0(bvtVar, true, false, new ub8(j10, (byte) 28));
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList4.add(Long.valueOf(((gc8) it.next()).b));
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj9 : list3) {
                    if (!arrayList4.contains(Long.valueOf(((Number) obj9).longValue()))) {
                        arrayList5.add(obj9);
                    }
                }
                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(new gc8(((Number) it2.next()).longValue(), j10));
                }
                StringBuilder sbN = coi.n("\n            DELETE FROM table_join_area_download_request_trails \n            WHERE areaDownloadRequestId = ? \n            AND canonicalTrailId NOT IN (");
                p45.l(list3.size(), sbN);
                sbN.append(")");
                sbN.append("\n");
                sbN.append("            ");
                khg.x0(bvtVar, false, true, new x32((Object) sbN.toString(), j10, (Object) list3, (byte) 5));
                return Unit.a;
        }
    }

    public /* synthetic */ lr(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
