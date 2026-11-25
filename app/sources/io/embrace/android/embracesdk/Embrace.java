package io.embrace.android.embracesdk;

import android.app.Activity;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.afj;
import defpackage.bl3;
import defpackage.blg;
import defpackage.c620;
import defpackage.c9j;
import defpackage.cal;
import defpackage.d7a;
import defpackage.d9o;
import defpackage.dgh;
import defpackage.dym;
import defpackage.ep1;
import defpackage.evw;
import defpackage.fk20;
import defpackage.g98;
import defpackage.ggz;
import defpackage.gw7;
import defpackage.hdj;
import defpackage.hij;
import defpackage.hym;
import defpackage.i550;
import defpackage.i92;
import defpackage.iaj;
import defpackage.ip1;
import defpackage.isi;
import defpackage.isv;
import defpackage.j8a;
import defpackage.j92;
import defpackage.m92;
import defpackage.mqh;
import defpackage.n1v;
import defpackage.nh60;
import defpackage.nij;
import defpackage.nq2;
import defpackage.om8;
import defpackage.ouw;
import defpackage.qkr;
import defpackage.qsv;
import defpackage.s39;
import defpackage.si3;
import defpackage.stg;
import defpackage.tos;
import defpackage.twm;
import defpackage.usr;
import defpackage.v39;
import defpackage.v7a;
import defpackage.vsr;
import defpackage.w4g;
import defpackage.w7a;
import defpackage.x520;
import defpackage.xej;
import defpackage.xsr;
import defpackage.y4g;
import defpackage.y6a;
import defpackage.y8o;
import defpackage.yaz;
import defpackage.yq10;
import defpackage.z4g;
import defpackage.zk3;
import defpackage.zrv;
import io.embrace.android.embracesdk.network.EmbraceNetworkRequest;
import io.embrace.android.embracesdk.spans.ErrorCode;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ<\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\u000fJD\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u000b\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0014J>\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJD\u0010\u001e\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ`\u0010*\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010'H\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0018\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0096\u0001¢\u0006\u0004\b.\u0010/J\u0018\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0096\u0001¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0096\u0001¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0004H\u0097\u0001¢\u0006\u0004\b5\u00106J(\u0010;\u001a\u00020'2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0096\u0001¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020'2\u0006\u00107\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b?\u0010\u0003J\u0018\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020@H\u0096\u0001¢\u0006\u0004\bB\u0010CJ\u0018\u0010D\u001a\u00020\n2\u0006\u0010A\u001a\u00020@H\u0096\u0001¢\u0006\u0004\bD\u0010CJ\u001a\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u0004H\u0096\u0001¢\u0006\u0004\bF\u0010\u0014J\u0010\u0010G\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\bG\u0010\u0003J\u001a\u0010I\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010\u0004H\u0097\u0001¢\u0006\u0004\bI\u0010\u0014J\u0010\u0010J\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\bJ\u0010\u0003J\u0018\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\bL\u0010\u0014J\u0018\u0010M\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\bM\u0010\u0014J\u0010\u0010N\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\bN\u0010\u0003J\u001a\u0010P\u001a\u00020\n2\b\u0010O\u001a\u0004\u0018\u00010\u0004H\u0097\u0001¢\u0006\u0004\bP\u0010\u0014J\u0010\u0010Q\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\bQ\u0010\u0003J*\u0010W\u001a\u00020S2\u0006\u0010R\u001a\u00020\u00042\b\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010V\u001a\u00020UH\u0096\u0001¢\u0006\u0004\bW\u0010XJ4\u0010[\u001a\u00020S2\u0006\u0010R\u001a\u00020\u00042\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010V\u001a\u00020UH\u0096\u0001¢\u0006\u0004\b[\u0010\\Jf\u0010d\u001a\u00028\u0000\"\n\b\u0000\u0010]*\u0004\u0018\u00010\u00012\u0006\u0010R\u001a\u00020\u00042\b\u0010T\u001a\u0004\u0018\u00010S2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_2\u0006\u0010V\u001a\u00020U2\f\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000bH\u0096\u0001¢\u0006\u0004\bd\u0010eJ^\u0010i\u001a\u00020'2\u0006\u0010R\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0006\u0010f\u001a\u00020Y2\b\u0010h\u001a\u0004\u0018\u00010g2\b\u0010T\u001a\u0004\u0018\u00010S2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_H\u0096\u0001¢\u0006\u0004\bi\u0010jJ\u001a\u0010l\u001a\u0004\u0018\u00010S2\u0006\u0010k\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\bl\u0010mJ\u0018\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020nH\u0096\u0001¢\u0006\u0004\bp\u0010qJ\u0018\u0010r\u001a\u00020'2\u0006\u0010R\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\br\u0010>J\u0018\u0010s\u001a\u00020'2\u0006\u0010R\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\bs\u0010>J\u0010\u0010t\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\bt\u0010\u0003J\u0010\u0010u\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\bu\u0010\u0003J\u0010\u0010v\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\bv\u0010\u0003J\u0018\u0010y\u001a\u00020\n2\u0006\u0010x\u001a\u00020wH\u0096\u0001¢\u0006\u0004\by\u0010zJ\u0018\u0010}\u001a\u00020\n2\u0006\u0010|\u001a\u00020{H\u0096\u0001¢\u0006\u0004\b}\u0010~J\u001c\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0096\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001d\u0010\u0085\u0001\u001a\u00020\n2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0096\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0014\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0096\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J#\u0010\u008a\u0001\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001a\u0010\u008c\u0001\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0005\b\u008c\u0001\u0010\u0014J\u0012\u0010\u008d\u0001\u001a\u00020\nH\u0096\u0001¢\u0006\u0005\b\u008d\u0001\u0010\u0003J\u001d\u0010\u0090\u0001\u001a\u00020\n2\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0096\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0092\u0001\u001a\u00020YH\u0096\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J-\u0010\u0094\u0001\u001a\u00020\n2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J5\u0010\u0096\u0001\u001a\u00020\n2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u0010R\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0006\u0010f\u001a\u00020YH\u0096\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001Ja\u0010\u0096\u0001\u001a\u00020\n2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u0010R\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0006\u0010f\u001a\u00020Y2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_2\b\u0010h\u001a\u0004\u0018\u00010gH\u0096\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0098\u0001J#\u0010\u0099\u0001\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u008b\u0001J+\u0010\u009a\u0001\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0006\u0010f\u001a\u00020YH\u0096\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001JW\u0010\u009a\u0001\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0006\u0010f\u001a\u00020Y2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_2\b\u0010h\u001a\u0004\u0018\u00010gH\u0096\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009c\u0001J&\u0010\u009e\u0001\u001a\u00020\n2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0001H\u0096\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0012\u0010 \u0001\u001a\u00020\u0000H\u0007¢\u0006\u0006\b \u0001\u0010¡\u0001R\u0017\u0010¢\u0001\u001a\u00020'8\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010¥\u0001\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b¤\u0001\u00106R\u0018\u0010§\u0001\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b¦\u0001\u00106R\u0018\u0010«\u0001\u001a\u00030¨\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001¨\u0006¬\u0001"}, d2 = {"Lio/embrace/android/embracesdk/Embrace;", "", "<init>", "()V", "", ContentType.Message.TYPE, "Lio/embrace/android/embracesdk/Severity;", "severity", "", "properties", "", "logMessage", "(Ljava/lang/String;Lio/embrace/android/embracesdk/Severity;Ljava/util/Map;)V", "", "attachment", "(Ljava/lang/String;Lio/embrace/android/embracesdk/Severity;Ljava/util/Map;[B)V", "attachmentId", "attachmentUrl", "(Ljava/lang/String;Lio/embrace/android/embracesdk/Severity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "logInfo", "(Ljava/lang/String;)V", "logWarning", "logError", "", "throwable", "logException", "(Ljava/lang/Throwable;Lio/embrace/android/embracesdk/Severity;Ljava/util/Map;Ljava/lang/String;)V", "", "Ljava/lang/StackTraceElement;", "stacktraceElements", "logCustomStacktrace", "([Ljava/lang/StackTraceElement;Lio/embrace/android/embracesdk/Severity;Ljava/util/Map;Ljava/lang/String;)V", LinkHeader.Parameters.Title, "body", "topic", "id", "", "notificationPriority", "messageDeliveredPriority", "", "isNotification", "hasData", "logPushNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lio/embrace/android/embracesdk/network/EmbraceNetworkRequest;", "networkRequest", "recordNetworkRequest", "(Lio/embrace/android/embracesdk/network/EmbraceNetworkRequest;)V", "Ly4g;", "modifier", "addHttpRequestInfoModifier", "(Ly4g;)V", "removeHttpRequestInfoModifier", "generateW3cTraceparent", "()Ljava/lang/String;", Action.KEY_ATTRIBUTE, "value", "Lqkr;", Action.SCOPE_ATTRIBUTE, "addUserSessionProperty", "(Ljava/lang/String;Ljava/lang/String;Lqkr;)Z", "removeUserSessionProperty", "(Ljava/lang/String;)Z", "endUserSession", "Lc620;", "listener", "addUserSessionListener", "(Lc620;)V", "removeUserSessionListener", "userId", "setUserIdentifier", "clearUserIdentifier", "email", "setUserEmail", "clearUserEmail", "persona", "addUserPersona", "clearUserPersona", "clearAllUserPersonas", "username", "setUsername", "clearUsername", "name", "Lv7a;", "parent", "Lnq2;", "autoTerminationMode", "createSpan", "(Ljava/lang/String;Lv7a;Lnq2;)Lv7a;", "", "startTimeMs", "startSpan", "(Ljava/lang/String;Lv7a;Ljava/lang/Long;Lnq2;)Lv7a;", "T", "attributes", "", "Lw7a;", "events", "Lkotlin/Function0;", "code", "recordSpan", "(Ljava/lang/String;Lv7a;Ljava/util/Map;Ljava/util/List;Lnq2;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "endTimeMs", "Lio/embrace/android/embracesdk/spans/ErrorCode;", "errorCode", "recordCompletedSpan", "(Ljava/lang/String;JJLio/embrace/android/embracesdk/spans/ErrorCode;Lv7a;Ljava/util/Map;Ljava/util/List;)Z", "spanId", "getSpan", "(Ljava/lang/String;)Lv7a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "start", "(Landroid/content/Context;)V", "startView", "endView", "disable", "applicationInitStart", "applicationInitEnd", "Lxej;", "logRecordExporter", "addLogRecordExporter", "(Lxej;)V", "Louw;", "spanExporter", "addSpanExporter", "(Louw;)V", "Levw;", "spanProcessor", "addSpanProcessor", "(Levw;)V", "Lafj;", "logRecordProcessor", "addLogRecordProcessor", "(Lafj;)V", "Ly8o;", "getOpenTelemetryKotlin", "()Ly8o;", "setResourceAttribute", "(Ljava/lang/String;Ljava/lang/String;)V", "addBreadcrumb", "appReady", "Landroid/app/Activity;", ggz.ACTIVITY, "activityLoaded", "(Landroid/app/Activity;)V", "getSdkCurrentTimeMs", "()J", "addLoadTraceAttribute", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "addLoadTraceChildSpan", "(Landroid/app/Activity;Ljava/lang/String;JJ)V", "(Landroid/app/Activity;Ljava/lang/String;JJLjava/util/Map;Ljava/util/List;Lio/embrace/android/embracesdk/spans/ErrorCode;)V", "addStartupTraceAttribute", "addStartupTraceChildSpan", "(Ljava/lang/String;JJ)V", "(Ljava/lang/String;JJLjava/util/Map;Ljava/util/List;Lio/embrace/android/embracesdk/spans/ErrorCode;)V", "navigationController", "observeNavigation", "(Landroid/app/Activity;Ljava/lang/Object;)V", "getInstance", "()Lio/embrace/android/embracesdk/Embrace;", "isStarted", "()Z", "getDeviceId", "deviceId", "getCurrentUserSessionId", "currentUserSessionId", "Lio/embrace/android/embracesdk/LastRunEndState;", "getLastRunEndState", "()Lio/embrace/android/embracesdk/LastRunEndState;", "lastRunEndState", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Embrace implements hij, yaz {
    public static final Embrace INSTANCE = new Embrace();
    private final /* synthetic */ y6a $$delegate_0 = d7a.a;

    private Embrace() {
    }

    @v39
    public static final Embrace getInstance() {
        return INSTANCE;
    }

    public void activityLoaded(Activity activity) {
        activity.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.a(activity);
    }

    public void addBreadcrumb(String message) {
        g98 g98Var;
        bl3 bl3Var;
        message.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        zk3 zk3Var = y6aVar.l;
        zk3Var.getClass();
        if (!zk3Var.a.j("add_breadcrumb", true) || (g98Var = (g98) zk3Var.c.getValue(zk3Var, zk3.d[0])) == null || (bl3Var = (bl3) g98Var.a()) == null) {
            return;
        }
        bl3Var.g(zk3Var.b.d(), message);
    }

    public void addHttpRequestInfoModifier(y4g modifier) {
        z4g z4gVar;
        modifier.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        dym dymVar = y6aVar.g;
        dymVar.getClass();
        if (!dymVar.a.j("add_http_request_info_modifier", true) || (z4gVar = (z4g) dymVar.c.getValue(dymVar, dym.e[2])) == null) {
            return;
        }
        z4gVar.a();
        throw null;
    }

    public void addLoadTraceAttribute(Activity activity, String key, String value) {
        activity.getClass();
        key.getClass();
        value.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.b(activity, key, value);
    }

    public void addLoadTraceChildSpan(Activity activity, String name, long startTimeMs, long endTimeMs, Map<String, String> attributes, List<w7a> events, ErrorCode errorCode) {
        activity.getClass();
        name.getClass();
        attributes.getClass();
        events.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.d(activity, name, startTimeMs, endTimeMs, attributes, events, errorCode);
    }

    public void addLogRecordExporter(xej logRecordExporter) {
        logRecordExporter.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.k.d(logRecordExporter);
    }

    public void addLogRecordProcessor(afj logRecordProcessor) {
        logRecordProcessor.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.k.e(logRecordProcessor);
    }

    public void addSpanExporter(ouw spanExporter) {
        spanExporter.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.k.f(spanExporter);
    }

    public void addSpanProcessor(evw spanProcessor) {
        spanProcessor.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.k.g(spanProcessor);
    }

    public void addStartupTraceAttribute(String key, String value) {
        key.getClass();
        value.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.e(key, value);
    }

    public void addStartupTraceChildSpan(String name, long startTimeMs, long endTimeMs, Map<String, String> attributes, List<w7a> events, ErrorCode errorCode) {
        name.getClass();
        attributes.getClass();
        events.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.g(name, startTimeMs, endTimeMs, attributes, events, errorCode);
    }

    public void addUserPersona(String persona) {
        x520 x520VarA;
        persona.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        yq10 yq10Var = y6aVar.e;
        yq10Var.getClass();
        if (!yq10Var.a.j("add_user_persona", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).a(persona);
    }

    public void addUserSessionListener(c620 listener) {
        listener.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.f.a();
        throw null;
    }

    public boolean addUserSessionProperty(String key, String value, qkr scope) {
        key.getClass();
        value.getClass();
        scope.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return y6aVar.f.b(key, value, scope);
    }

    public void appReady() {
        this.$$delegate_0.m.h();
    }

    public void applicationInitEnd() {
        y6a y6aVar = this.$$delegate_0;
        if (y6aVar.d.j("application_init_end", false)) {
            ep1 ep1VarI = y6aVar.c.p().i();
            if (y6aVar.o != null) {
                ((ip1) ep1VarI).a(y6aVar.o);
            }
            nh60.l(ep1VarI);
        }
    }

    public void applicationInitStart() {
        y6a y6aVar = this.$$delegate_0;
        if (y6aVar.o == null) {
            y6aVar.o = Long.valueOf(((blg) y6aVar.c.g()).a().d());
        }
    }

    public void clearAllUserPersonas() {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("clear_user_personas", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).b();
    }

    @v39
    public void clearUserEmail() {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("clear_user_email", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).c();
    }

    public void clearUserIdentifier() {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("clear_user_identifier", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).d();
    }

    public void clearUserPersona(String persona) {
        x520 x520VarA;
        persona.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        yq10 yq10Var = y6aVar.e;
        yq10Var.getClass();
        if (!yq10Var.a.j("clear_user_persona", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).e(persona);
    }

    @v39
    public void clearUsername() {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("clear_username", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).f();
    }

    public v7a createSpan(String name, v7a parent, nq2 autoTerminationMode) {
        name.getClass();
        autoTerminationMode.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return y6aVar.b.l(name, parent, autoTerminationMode);
    }

    public void disable() {
        y6a y6aVar = this.$$delegate_0;
        synchronized (y6aVar.n) {
            try {
                if (((AtomicBoolean) y6aVar.d.e).get()) {
                    ((d9o) y6aVar.c.m()).a().a();
                    File filesDir = y6aVar.c.e().s().getFilesDir();
                    File cacheDir = y6aVar.c.e().s().getCacheDir();
                    synchronized (y6aVar.n) {
                        ((AtomicBoolean) y6aVar.d.e).set(false);
                        y6aVar.c.c();
                        Unit unit = Unit.a;
                    }
                    Executors.newSingleThreadExecutor().execute(new om8(y6aVar, filesDir, cacheDir, (byte) 16));
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void endUserSession() {
        this.$$delegate_0.f.c();
    }

    public boolean endView(String name) {
        fk20 fk20Var;
        name.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        s39 s39Var = y6aVar.i;
        s39Var.getClass();
        if (!((c9j) s39Var.d).j("end_view", true) || (fk20Var = (fk20) ((cal) s39Var.c).d().i().b(tos.a.b(fk20.class))) == null) {
            return false;
        }
        return fk20Var.g(name);
    }

    @v39
    public String generateW3cTraceparent() {
        this.$$delegate_0.g.getClass();
        return si3.A();
    }

    public String getCurrentUserSessionId() {
        n1v n1vVar = this.$$delegate_0.j;
        zrv zrvVar = (zrv) n1vVar.b.getValue(n1vVar, n1v.e[0]);
        if (zrvVar == null || !n1vVar.a.j("get_current_session_id", true)) {
            return null;
        }
        return zrvVar.b();
    }

    public String getDeviceId() {
        String str;
        n1v n1vVar = this.$$delegate_0.j;
        return (!n1vVar.a.j("get_device_id", true) || (str = (String) n1vVar.c.getValue(n1vVar, n1v.e[1])) == null) ? "" : str;
    }

    public LastRunEndState getLastRunEndState() {
        n1v n1vVar = this.$$delegate_0.j;
        boolean zA = n1vVar.a();
        i550 i550Var = n1vVar.d;
        if (zA) {
            dgh[] dghVarArr = n1v.e;
            if (((mqh) i550Var.getValue(n1vVar, dghVarArr[2])) != null) {
                mqh mqhVar = (mqh) i550Var.getValue(n1vVar, dghVarArr[2]);
                return (mqhVar == null || !mqhVar.a()) ? LastRunEndState.CLEAN_EXIT : LastRunEndState.CRASH;
            }
        }
        return LastRunEndState.INVALID;
    }

    public y8o getOpenTelemetryKotlin() {
        return this.$$delegate_0.k.p();
    }

    public long getSdkCurrentTimeMs() {
        return this.$$delegate_0.m.i();
    }

    public v7a getSpan(String spanId) {
        spanId.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return y6aVar.b.y(spanId);
    }

    public boolean isStarted() {
        return this.$$delegate_0.j.a();
    }

    public void logCustomStacktrace(StackTraceElement[] stacktraceElements, Severity severity, Map<String, ? extends Object> properties, String message) {
        stacktraceElements.getClass();
        severity.getClass();
        properties.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        nij.b(nijVar, severity, message == null ? "" : message, properties, new gw7((String) null, message, nijVar.d(stacktraceElements), hdj.HANDLED), null, 16);
    }

    public void logError(String message) {
        message.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        isi.T(nijVar, message, Severity.ERROR);
    }

    public void logException(Throwable throwable, Severity severity, Map<String, ? extends Object> properties, String message) {
        StackTraceElement[] stackTrace;
        throwable.getClass();
        severity.getClass();
        properties.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        String message2 = throwable.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        String str = message == null ? message2 : message;
        String simpleName = throwable.getClass().getSimpleName();
        try {
            stackTrace = throwable.getStackTrace();
        } catch (Exception unused) {
            stackTrace = null;
        }
        nij.b(nijVar, severity, str, properties, new gw7(simpleName, message2, stackTrace != null ? nijVar.d(stackTrace) : null, hdj.HANDLED), null, 16);
    }

    public void logInfo(String message) {
        message.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        isi.T(nijVar, message, Severity.INFO);
    }

    public void logMessage(String message, Severity severity, Map<String, ? extends Object> properties, String attachmentId, String attachmentUrl) {
        message.getClass();
        severity.getClass();
        properties.getClass();
        attachmentId.getClass();
        attachmentUrl.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        m92 m92Var = (m92) nijVar.d.getValue(nijVar, nij.i[1]);
        if (m92Var != null) {
            j92 j92VarC = m92Var.c(attachmentId, attachmentUrl);
            nijVar.a(j92VarC);
            nij.b(nijVar, severity, message, properties, null, j92VarC, 8);
        }
    }

    @v39
    public void logPushNotification(String title, String body, String topic, String id, Integer notificationPriority, Integer messageDeliveredPriority, Boolean isNotification, Boolean hasData) {
        if (!this.$$delegate_0.h.b.j("log_push_notification", true) || hasData == null || isNotification == null || messageDeliveredPriority == null) {
            return;
        }
        usr usrVar = vsr.Builder;
        boolean zBooleanValue = hasData.booleanValue();
        boolean zBooleanValue2 = isNotification.booleanValue();
        usrVar.getClass();
        vsr vsrVarA = usr.a(zBooleanValue, zBooleanValue2);
        xsr xsrVarZ = iaj.Z();
        if (xsrVarZ != null) {
            xsrVarZ.g(title, body, topic, id, notificationPriority, vsrVarA);
        }
    }

    public void logWarning(String message) {
        message.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        isi.T(nijVar, message, Severity.WARNING);
    }

    public void observeNavigation(Activity activity, Object navigationController) {
        activity.getClass();
        navigationController.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.j(activity, navigationController);
    }

    public boolean recordCompletedSpan(String name, long startTimeMs, long endTimeMs, ErrorCode errorCode, v7a parent, Map<String, String> attributes, List<w7a> events) {
        name.getClass();
        attributes.getClass();
        events.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return y6aVar.b.I(name, startTimeMs, endTimeMs, errorCode, parent, attributes, events);
    }

    public void recordNetworkRequest(EmbraceNetworkRequest networkRequest) {
        networkRequest.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        dym dymVar = y6aVar.g;
        dymVar.getClass();
        i550 i550Var = dymVar.b;
        if (dymVar.a.j("record_network_request", true)) {
            String url = networkRequest.getUrl();
            String httpMethod = networkRequest.getHttpMethod();
            long startTime = networkRequest.getStartTime();
            long endTime = networkRequest.getEndTime();
            Long bytesSent = networkRequest.getBytesSent();
            Long bytesReceived = networkRequest.getBytesReceived();
            Integer responseCode = networkRequest.getResponseCode();
            String errorType = networkRequest.getErrorType();
            String errorMessage = networkRequest.getErrorMessage();
            String traceId = networkRequest.getTraceId();
            String w3cTraceparent = networkRequest.getW3cTraceparent();
            networkRequest.getNetworkCaptureData();
            w4g w4gVar = new w4g(url, httpMethod, startTime, endTime, bytesSent, bytesReceived, responseCode, errorType, errorMessage, traceId, w3cTraceparent, null);
            dgh[] dghVarArr = dym.e;
            stg stgVar = (stg) i550Var.getValue(dymVar, dghVarArr[1]);
            hym hymVar = stgVar != null ? (hym) stgVar.b(tos.a.b(hym.class)) : null;
            stg stgVar2 = (stg) i550Var.getValue(dymVar, dghVarArr[1]);
            twm twmVar = stgVar2 != null ? (twm) stgVar2.b(tos.a.b(twm.class)) : null;
            if (hymVar != null) {
                hymVar.i(w4gVar);
            }
            if (twmVar != null) {
                twmVar.i(w4gVar);
            }
            isv isvVar = (isv) dymVar.d.getValue(dymVar, dghVarArr[3]);
            if (isvVar != null) {
                ((qsv) isvVar).h();
            }
        }
    }

    public <T> T recordSpan(String name, v7a parent, Map<String, String> attributes, List<w7a> events, nq2 autoTerminationMode, Function0<? extends T> code) {
        name.getClass();
        attributes.getClass();
        events.getClass();
        autoTerminationMode.getClass();
        code.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return (T) y6aVar.b.J(name, parent, attributes, events, autoTerminationMode, code);
    }

    public void removeHttpRequestInfoModifier(y4g modifier) {
        z4g z4gVar;
        modifier.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        dym dymVar = y6aVar.g;
        dymVar.getClass();
        if (!dymVar.a.j("remove_http_request_info_modifier", true) || (z4gVar = (z4g) dymVar.c.getValue(dymVar, dym.e[2])) == null) {
            return;
        }
        z4gVar.b();
        throw null;
    }

    public void removeUserSessionListener(c620 listener) {
        listener.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.f.d();
        throw null;
    }

    public boolean removeUserSessionProperty(String key) {
        key.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        return y6aVar.f.e(key);
    }

    public void setResourceAttribute(String key, String value) {
        key.getClass();
        value.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.k.y(key, value);
    }

    @v39
    public void setUserEmail(String email) {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("set_user_email", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).k(email);
    }

    public void setUserIdentifier(String userId) {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("set_user_identifier", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).l(userId);
    }

    @v39
    public void setUsername(String username) {
        x520 x520VarA;
        yq10 yq10Var = this.$$delegate_0.e;
        if (!yq10Var.a.j("set_username", true) || (x520VarA = yq10Var.a()) == null) {
            return;
        }
        ((j8a) x520VarA).m(username);
    }

    public void start(Context context) {
        context.getClass();
        this.$$delegate_0.b(context);
    }

    @Override // defpackage.yaz
    public v7a startSpan(String name, v7a parent, Long startTimeMs, nq2 autoTerminationMode) {
        name.getClass();
        autoTerminationMode.getClass();
        return this.$$delegate_0.startSpan(name, parent, startTimeMs, autoTerminationMode);
    }

    public boolean startView(String name) {
        fk20 fk20Var;
        name.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        s39 s39Var = y6aVar.i;
        s39Var.getClass();
        if (!((c9j) s39Var.d).j("start_view", true) || (fk20Var = (fk20) ((cal) s39Var.c).d().i().b(tos.a.b(fk20.class))) == null) {
            return false;
        }
        fk20Var.h(name, true);
        return true;
    }

    public void addStartupTraceChildSpan(String name, long startTimeMs, long endTimeMs) {
        name.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.f(name, startTimeMs, endTimeMs);
    }

    public void addLoadTraceChildSpan(Activity activity, String name, long startTimeMs, long endTimeMs) {
        activity.getClass();
        name.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        y6aVar.m.c(activity, name, startTimeMs, endTimeMs);
    }

    @Override // defpackage.hij
    public void logMessage(String message, Severity severity, Map<String, ? extends Object> properties) {
        message.getClass();
        severity.getClass();
        properties.getClass();
        this.$$delegate_0.logMessage(message, severity, properties);
    }

    public void logMessage(String message, Severity severity, Map<String, ? extends Object> properties, byte[] attachment) {
        message.getClass();
        severity.getClass();
        properties.getClass();
        attachment.getClass();
        y6a y6aVar = this.$$delegate_0;
        y6aVar.getClass();
        nij nijVar = y6aVar.h;
        nijVar.getClass();
        m92 m92Var = (m92) nijVar.d.getValue(nijVar, nij.i[1]);
        if (m92Var != null) {
            i92 i92VarB = m92Var.b(attachment);
            nijVar.a(i92VarB);
            nij.b(nijVar, severity, message, properties, null, i92VarB, 8);
        }
    }
}
