package io.ktor.websocket;

import ch.qos.logback.classic.Level;
import defpackage.cs;
import defpackage.d8j;
import defpackage.em3;
import defpackage.fbu;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.InternalAPI;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.MemoryKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a$\u0010\u000b\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lssw;", "", "maskKey", "mask", "(Lssw;I)Lssw;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/websocket/Frame;", "frame", "", "masking", "", "writeFrame", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/websocket/Frame;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "", "maxFrameSize", "lastOpcode", "readFrame", "(Lio/ktor/utils/io/ByteReadChannel;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RawWebSocketCommonKt {

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$readFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", l = {226, 227, 246, 247, 255, 263}, m = "readFrame")
    public static final class AnonymousClass1 extends yk6 {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RawWebSocketCommonKt.readFrame(null, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", l = {183, 193, 196, 197, 205, 211}, m = "writeFrame")
    public static final class C04951 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C04951(Continuation<? super C04951> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RawWebSocketCommonKt.writeFrame(null, null, false, this);
        }
    }

    private static final ssw mask(ssw sswVar, int i) {
        return (ssw) MemoryKt.withMemory(4, new cs(i, (Object) sswVar, (byte) 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ssw mask$lambda$2(int i, ssw sswVar, byte[] bArr) {
        bArr.getClass();
        MemoryKt.storeIntAt(bArr, 0, i);
        em3 em3Var = new em3();
        int remaining = (int) ByteReadPacketKt.getRemaining(sswVar);
        for (int i2 = 0; i2 < remaining; i2++) {
            em3Var.A0((byte) (sswVar.readByte() ^ bArr[i2 % 4]));
        }
        return em3Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x020c  */
    /* JADX WARN: Code duplicated, block: B:108:0x020f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0215  */
    /* JADX WARN: Code duplicated, block: B:112:0x0218  */
    /* JADX WARN: Code duplicated, block: B:115:0x021e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0221  */
    /* JADX WARN: Code duplicated, block: B:121:0x022e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0232  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:72:0x018b  */
    /* JADX WARN: Code duplicated, block: B:79:0x019e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    @InternalAPI
    public static final Object readFrame(ByteReadChannel byteReadChannel, long j, int i, Continuation<? super Frame> continuation) throws FrameTooBigException, ProtocolViolationException, EOFException {
        AnonymousClass1 anonymousClass1;
        long j2;
        int i2;
        Object obj;
        byte bByteValue;
        Object obj2;
        int i3;
        long j3;
        byte b;
        ByteReadChannel byteReadChannel2;
        byte bByteValue2;
        int i4;
        int i5;
        FrameType frameType;
        int i6;
        int i7;
        Object obj3;
        byte b2;
        int i8;
        FrameType frameType2;
        Object obj4;
        long jShortValue;
        ByteReadChannel byteReadChannel3;
        FrameType frameType3;
        byte b3;
        long j4;
        long j5;
        boolean z;
        int i9;
        Object obj5;
        int i10;
        int i11;
        FrameType frameType4;
        ssw sswVarMask;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ByteReadChannel byteReadChannel4 = byteReadChannel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i12 = anonymousClass1.label;
            if ((i12 & Level.ALL_INT) != 0) {
                anonymousClass1.label = i12 - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj6 = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        switch (anonymousClass1.label) {
            case 0:
                hzg.W(obj6);
                anonymousClass1.L$0 = byteReadChannel4;
                j2 = j;
                anonymousClass1.J$0 = j2;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 1;
                obj = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj != vo6Var) {
                    bByteValue = ((Number) obj).byteValue();
                    anonymousClass1.L$0 = byteReadChannel4;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.B$0 = bByteValue;
                    anonymousClass1.label = 2;
                    obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                    if (obj2 != vo6Var) {
                        i3 = i2;
                        obj6 = obj2;
                        j3 = j2;
                        b = bByteValue;
                        byteReadChannel2 = byteReadChannel4;
                        bByteValue2 = ((Number) obj6).byteValue();
                        i4 = b & 15;
                        if (i4 != 0 && i3 == 0) {
                            throw new ProtocolViolationException("Can't continue finished frames");
                        }
                        if (i4 == 0) {
                            i5 = i3;
                        } else {
                            i5 = i4;
                        }
                        frameType = FrameType.INSTANCE.get(i5);
                        if (frameType == null) {
                            throw new ProtocolViolationException(fbu.f(i5, "Unsupported opcode: "));
                        }
                        if (i4 == 0 && i3 != 0 && !frameType.getControlFrame()) {
                            throw new ProtocolViolationException("Can't start new data frame before finishing previous one");
                        }
                        if ((b & 128) != 0) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        if (!frameType.getControlFrame() && i6 == 0) {
                            throw new ProtocolViolationException("control frames can't be fragmented");
                        }
                        i7 = bByteValue2 & 127;
                        if (i7 == 126) {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue2;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.label = 3;
                            obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                            if (obj3 != vo6Var) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj3;
                                frameType2 = frameType;
                                jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                byteReadChannel3 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        k530.a();
                                        return null;
                                    }
                                    i9 = -1;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = byteReadChannel3;
                                anonymousClass1.L$1 = frameType3;
                                anonymousClass1.J$0 = j4;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.J$1 = j5;
                                anonymousClass1.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                                if (obj5 != vo6Var) {
                                    int i13 = i6;
                                    obj6 = obj5;
                                    i10 = i13;
                                    int iIntValue = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        } else if (i7 != 127) {
                            jShortValue = i7;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType;
                            b3 = b;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame() && j5 > 125) {
                                throw new ProtocolViolationException("control frames can't be larger than 125 bytes");
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    k530.a();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != vo6Var) {
                                int i14 = i6;
                                obj6 = obj5;
                                i10 = i14;
                                int iIntValue2 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue2;
                                if (j5 <= 2147483647L || j5 > j4) {
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = frameType3;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.I$1 = i9;
                                anonymousClass1.label = 6;
                                Object packet = ByteReadChannelOperationsKt.readPacket(byteReadChannel3, (int) j5, anonymousClass1);
                                if (packet != vo6Var) {
                                    i11 = i6;
                                    obj6 = packet;
                                    frameType4 = frameType3;
                                    sswVarMask = (ssw) obj6;
                                    if (i9 != -1) {
                                        sswVarMask = mask(sswVarMask, i9);
                                    }
                                    Frame.Companion companion = Frame.INSTANCE;
                                    if (i11 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    byte[] bArrN = d8j.N(sswVarMask);
                                    if ((b3 & 64) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if ((b3 & HttpConstants.SP) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if ((b3 & 16) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    return companion.byType(z2, frameType4, bArrN, z3, z4, z5);
                                }
                            }
                        } else {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue2;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.label = 4;
                            obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                            if (obj4 != vo6Var) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj4;
                                frameType2 = frameType;
                                jShortValue = ((Number) obj6).longValue();
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                byteReadChannel3 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        k530.a();
                                        return null;
                                    }
                                    i9 = -1;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = byteReadChannel3;
                                anonymousClass1.L$1 = frameType3;
                                anonymousClass1.J$0 = j4;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.J$1 = j5;
                                anonymousClass1.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                                if (obj5 != vo6Var) {
                                    int i15 = i6;
                                    obj6 = obj5;
                                    i10 = i15;
                                    int iIntValue3 = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue3;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 1:
                int i16 = anonymousClass1.I$0;
                j2 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) anonymousClass1.L$0;
                hzg.W(obj6);
                i2 = i16;
                byteReadChannel4 = byteReadChannel5;
                obj = obj6;
                bByteValue = ((Number) obj).byteValue();
                anonymousClass1.L$0 = byteReadChannel4;
                anonymousClass1.J$0 = j2;
                anonymousClass1.I$0 = i2;
                anonymousClass1.B$0 = bByteValue;
                anonymousClass1.label = 2;
                obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj2 != vo6Var) {
                    i3 = i2;
                    obj6 = obj2;
                    j3 = j2;
                    b = bByteValue;
                    byteReadChannel2 = byteReadChannel4;
                    bByteValue2 = ((Number) obj6).byteValue();
                    i4 = b & 15;
                    if (i4 != 0) {
                    }
                    if (i4 == 0) {
                        i5 = i3;
                    } else {
                        i5 = i4;
                    }
                    frameType = FrameType.INSTANCE.get(i5);
                    if (frameType == null) {
                        throw new ProtocolViolationException(fbu.f(i5, "Unsupported opcode: "));
                    }
                    if (i4 == 0) {
                    }
                    if ((b & 128) != 0) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    if (!frameType.getControlFrame()) {
                    }
                    i7 = bByteValue2 & 127;
                    if (i7 == 126) {
                        anonymousClass1.L$0 = byteReadChannel2;
                        anonymousClass1.L$1 = frameType;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.B$0 = b;
                        anonymousClass1.B$1 = bByteValue2;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.label = 3;
                        obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                        if (obj3 != vo6Var) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj3;
                            frameType2 = frameType;
                            jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    k530.a();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != vo6Var) {
                                int i17 = i6;
                                obj6 = obj5;
                                i10 = i17;
                                int iIntValue4 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue4;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    } else if (i7 != 127) {
                        jShortValue = i7;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType;
                        b3 = b;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                k530.a();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != vo6Var) {
                            int i18 = i6;
                            obj6 = obj5;
                            i10 = i18;
                            int iIntValue5 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue5;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    } else {
                        anonymousClass1.L$0 = byteReadChannel2;
                        anonymousClass1.L$1 = frameType;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.B$0 = b;
                        anonymousClass1.B$1 = bByteValue2;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.label = 4;
                        obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                        if (obj4 != vo6Var) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj4;
                            frameType2 = frameType;
                            jShortValue = ((Number) obj6).longValue();
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    k530.a();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != vo6Var) {
                                int i19 = i6;
                                obj6 = obj5;
                                i10 = i19;
                                int iIntValue6 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue6;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    }
                    break;
                }
                return vo6Var;
            case 2:
                byte b4 = anonymousClass1.B$0;
                i3 = anonymousClass1.I$0;
                long j6 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel6 = (ByteReadChannel) anonymousClass1.L$0;
                hzg.W(obj6);
                byteReadChannel2 = byteReadChannel6;
                j3 = j6;
                b = b4;
                bByteValue2 = ((Number) obj6).byteValue();
                i4 = b & 15;
                if (i4 != 0) {
                }
                if (i4 == 0) {
                    i5 = i3;
                } else {
                    i5 = i4;
                }
                frameType = FrameType.INSTANCE.get(i5);
                if (frameType == null) {
                    throw new ProtocolViolationException(fbu.f(i5, "Unsupported opcode: "));
                }
                if (i4 == 0) {
                }
                if ((b & 128) != 0) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                if (!frameType.getControlFrame()) {
                }
                i7 = bByteValue2 & 127;
                if (i7 == 126) {
                    anonymousClass1.L$0 = byteReadChannel2;
                    anonymousClass1.L$1 = frameType;
                    anonymousClass1.J$0 = j3;
                    anonymousClass1.B$0 = b;
                    anonymousClass1.B$1 = bByteValue2;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.label = 3;
                    obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                    if (obj3 != vo6Var) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj3;
                        frameType2 = frameType;
                        jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                k530.a();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != vo6Var) {
                            int i110 = i6;
                            obj6 = obj5;
                            i10 = i110;
                            int iIntValue7 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue7;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                    break;
                } else if (i7 != 127) {
                    jShortValue = i7;
                    byteReadChannel3 = byteReadChannel2;
                    frameType3 = frameType;
                    b3 = b;
                    j4 = j3;
                    j5 = jShortValue;
                    if (!frameType3.getControlFrame()) {
                    }
                    if ((bByteValue2 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (z) {
                            k530.a();
                            return null;
                        }
                        i9 = -1;
                        if (j5 <= 2147483647L) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                    anonymousClass1.L$0 = byteReadChannel3;
                    anonymousClass1.L$1 = frameType3;
                    anonymousClass1.J$0 = j4;
                    anonymousClass1.B$0 = b3;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.J$1 = j5;
                    anonymousClass1.label = 5;
                    obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                    if (obj5 != vo6Var) {
                        int i111 = i6;
                        obj6 = obj5;
                        i10 = i111;
                        int iIntValue8 = ((Number) obj6).intValue();
                        i6 = i10;
                        i9 = iIntValue8;
                        if (j5 <= 2147483647L) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                } else {
                    anonymousClass1.L$0 = byteReadChannel2;
                    anonymousClass1.L$1 = frameType;
                    anonymousClass1.J$0 = j3;
                    anonymousClass1.B$0 = b;
                    anonymousClass1.B$1 = bByteValue2;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.label = 4;
                    obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                    if (obj4 != vo6Var) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj4;
                        frameType2 = frameType;
                        jShortValue = ((Number) obj6).longValue();
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                k530.a();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != vo6Var) {
                            int i112 = i6;
                            obj6 = obj5;
                            i10 = i112;
                            int iIntValue9 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue9;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                }
                return vo6Var;
            case 3:
                i8 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                hzg.W(obj6);
                jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                byteReadChannel3 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        k530.a();
                        return null;
                    }
                    i9 = -1;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                anonymousClass1.L$0 = byteReadChannel3;
                anonymousClass1.L$1 = frameType3;
                anonymousClass1.J$0 = j4;
                anonymousClass1.B$0 = b3;
                anonymousClass1.I$0 = i6;
                anonymousClass1.J$1 = j5;
                anonymousClass1.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                if (obj5 != vo6Var) {
                    int i113 = i6;
                    obj6 = obj5;
                    i10 = i113;
                    int iIntValue10 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue10;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return vo6Var;
            case 4:
                i8 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                hzg.W(obj6);
                jShortValue = ((Number) obj6).longValue();
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                byteReadChannel3 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        k530.a();
                        return null;
                    }
                    i9 = -1;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                anonymousClass1.L$0 = byteReadChannel3;
                anonymousClass1.L$1 = frameType3;
                anonymousClass1.J$0 = j4;
                anonymousClass1.B$0 = b3;
                anonymousClass1.I$0 = i6;
                anonymousClass1.J$1 = j5;
                anonymousClass1.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                if (obj5 != vo6Var) {
                    int i114 = i6;
                    obj6 = obj5;
                    i10 = i114;
                    int iIntValue11 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue11;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return vo6Var;
            case 5:
                j5 = anonymousClass1.J$1;
                i10 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                j4 = anonymousClass1.J$0;
                frameType3 = (FrameType) anonymousClass1.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                hzg.W(obj6);
                int iIntValue12 = ((Number) obj6).intValue();
                i6 = i10;
                i9 = iIntValue12;
                if (j5 <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(j5);
            case 6:
                i9 = anonymousClass1.I$1;
                i11 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                FrameType frameType5 = (FrameType) anonymousClass1.L$0;
                hzg.W(obj6);
                frameType4 = frameType5;
                sswVarMask = (ssw) obj6;
                if (i9 != -1) {
                    sswVarMask = mask(sswVarMask, i9);
                }
                Frame.Companion companion2 = Frame.INSTANCE;
                if (i11 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                byte[] bArrN2 = d8j.N(sswVarMask);
                if ((b3 & 64) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((b3 & HttpConstants.SP) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((b3 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return companion2.byType(z2, frameType4, bArrN2, z3, z4, z5);
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126 A[PHI: r2 r6 r14
  0x0126: PHI (r2v22 io.ktor.websocket.Frame) = (r2v19 io.ktor.websocket.Frame), (r2v23 io.ktor.websocket.Frame) binds: [B:51:0x00fa, B:57:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x0126: PHI (r6v10 io.ktor.utils.io.ByteWriteChannel) = (r6v7 io.ktor.utils.io.ByteWriteChannel), (r6v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:51:0x00fa, B:57:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x0126: PHI (r14v9 boolean) = (r14v6 boolean), (r14v14 boolean) binds: [B:51:0x00fa, B:57:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010b, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeLong(r6, r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
    
        r12 = r14;
        r13 = r2;
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0123, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeShort(r6, (short) r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015e, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writePacket(r6, r13, r0) == r1) goto L71;
     */
    @io.ktor.utils.io.InternalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeFrame(io.ktor.utils.io.ByteWriteChannel r12, io.ktor.websocket.Frame r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt.writeFrame(io.ktor.utils.io.ByteWriteChannel, io.ktor.websocket.Frame, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
