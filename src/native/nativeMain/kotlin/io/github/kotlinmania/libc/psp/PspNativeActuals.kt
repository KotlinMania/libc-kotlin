@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.psp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.psp.cinterop.libcPspQueryIntrHandlerInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracAddStreamData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracDecodeData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetAtracID
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetBitrate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetBufferInfoForReseting
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetChannel
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetInternalErrorInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetLoopStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetMaxSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetNextDecodePosition
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetNextSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetRemainFrame
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetSecondBufferInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetSoundSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracGetStreamDataInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracReleaseAtracID
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracResetPlayPosition
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetDataAndGetID
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetHalfwayBuffer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetHalfwayBufferAndGetID
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetLoopNum
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAtracSetSecondBuffer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioChRelease
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioChReserve
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioChangeChannelConfig
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioChangeChannelVolume
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioGetChannelRestLen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioGetChannelRestLength
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioGetInputLength
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioInput
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioInputBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioInputInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioInputInitEx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput2ChangeLength
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput2GetRestSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput2OutputBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput2Release
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutput2Reserve
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutputBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutputPanned
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioOutputPannedBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioPollInputEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioSRCChRelease
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioSRCChReserve
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioSRCOutputBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioSetChannelDataLen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceAudioWaitInputEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlGetIdleCancelThreshold
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlGetSamplingCycle
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlGetSamplingMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlPeekBufferNegative
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlPeekBufferPositive
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlPeekLatch
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlReadBufferNegative
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlReadBufferPositive
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlReadLatch
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlSetIdleCancelThreshold
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlSetSamplingCycle
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceCtrlSetSamplingMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetAccumulatedHcount
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetCurrentHcount
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetFrameBuf
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetFramePerSec
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayGetVcount
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayIsForeground
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayIsVblank
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplaySetFrameBuf
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplaySetMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayWaitVblank
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayWaitVblankCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayWaitVblankStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceDisplayWaitVblankStartCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeBreak
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeContinue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeDrawSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeEdramGetAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeEdramGetSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeEdramSetAddrTranslation
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeGetCmd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeGetMtx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeGetStack
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeListDeQueue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeListEnQueue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeListEnQueueHead
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeListSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeListUpdateStallAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeRestoreContext
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeSaveContext
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeSetCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGeUnsetCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuAlphaFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuAmbient
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuAmbientColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuBeginObject
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuBlendFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuBoneMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuBreak
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuCallList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuCallMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuCheckList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClear
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClearColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClearDepth
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClearStencil
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClutLoad
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuClutMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuColorFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuColorMaterial
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuContinue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuCopyImage
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDepthBuffer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDepthFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDepthMask
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDepthOffset
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDepthRange
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDisable
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDispBuffer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDisplay
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawArray
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawArrayN
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawBezier
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawBuffer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawBufferList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuDrawSpline
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuEnable
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuEndObject
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuFinish
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuFinishId
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuFog
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuFrontFace
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuGetAllStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuGetMemory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLight
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLightAtt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLightColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLightMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLightSpot
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuLogicalOp
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuMaterial
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuModelColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuMorphWeight
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuOffset
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuPatchDivide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuPatchFrontFace
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuPatchPrim
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuPixelMask
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuScissor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSendCommandf
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSendCommandi
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSendList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSetAllStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSetCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSetDither
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSetMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuShadeModel
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSignal
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSpecular
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuStencilFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuStencilOp
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSwapBuffers
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexEnvColor
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexFilter
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexFlush
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexFunc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexImage
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexLevelMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexMapMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexOffset
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexProjMapMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexScale
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexSlope
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuTexWrap
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGuViewport
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumDrawArray
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumDrawArrayN
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumDrawBezier
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumDrawSpline
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumFastInverse
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumFullInverse
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumLoadIdentity
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumLoadMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumLookAt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumMatrixMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumMultMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumOrtho
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumPerspective
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumPopMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumPushMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumRotateX
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumRotateXYZ
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumRotateY
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumRotateZ
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumRotateZYX
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumScale
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumStoreMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumTranslate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceGumUpdateMatrix
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmIsHeadphoneExist
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmIsMicrophoneExist
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmIsRemoteExist
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmPeekCurrentKey
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmPeekLatch
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHprmReadLatch
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpAbortRequest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpAddExtraHeader
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpCreateConnection
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpCreateConnectionWithURL
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpCreateRequest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpCreateRequestWithURL
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpCreateTemplate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDeleteConnection
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDeleteHeader
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDeleteRequest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDeleteTemplate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDisableAuth
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDisableCache
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDisableCookie
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDisableKeepAlive
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpDisableRedirect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnableAuth
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnableCache
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnableCookie
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnableKeepAlive
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnableRedirect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpEndCache
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpGetAllHeader
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpGetContentLength
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpGetNetworkErrno
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpGetProxy
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpGetStatusCode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpInitCache
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpLoadSystemCookie
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpReadData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSaveSystemCookie
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSendRequest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetAuthInfoCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetConnectTimeOut
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetMallocFunction
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetProxy
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetRecvTimeOut
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetResHeaderMaxSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetResolveRetry
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetResolveTimeOut
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpSetSendTimeOut
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpsEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpsInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceHttpsLoadDefaultCert
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoAssign
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoCancel
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoChangeAsyncPriority
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoChdir
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoChstat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoClose
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoCloseAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoDclose
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoDevctl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoDopen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoDread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoGetAsyncStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoGetDevType
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoGetstat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoIoctl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoIoctlAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoLseek
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoLseek32
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoLseek32Async
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoLseekAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoMkdir
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoOpen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoOpenAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoPollAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoRead
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoReadAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoRemove
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoRename
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoRmdir
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoSetAsyncCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoUnassign
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoWaitAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoWaitAsyncCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoWrite
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceIoWriteAsync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceJpegCreateMJpeg
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceJpegDecodeMJpeg
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceJpegDeleteMJpeg
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceJpegFinishMJpeg
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceJpegInitMJpeg
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelAllocPartitionMemory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelAllocateFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelAllocateFplCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelAllocateVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelAllocateVplCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelAlarm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelReceiveMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelVTimerHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCancelWakeupThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelChangeCurrentThreadAttr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelChangeThreadPriority
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCheckCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCheckThreadStack
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelClearEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCpuResumeIntr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCpuResumeIntrWithSync
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCpuSuspendIntr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateSema
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateVTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelCreateVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDcacheInvalidateRange
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDcacheWritebackAll
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDcacheWritebackInvalidateAll
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDcacheWritebackInvalidateRange
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDcacheWritebackRange
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDelaySysClockThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDelaySysClockThreadCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDelayThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDelayThreadCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteSema
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteVTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDeleteVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDevkitVersion
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelDisableSubIntr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelEnableSubIntr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelExitDeleteThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelExitGame
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelExitThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelFreeFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelFreePartitionMemory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelFreeVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetBlockHeadAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetCallbackCount
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetCompiledSdkVersion
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetModuleIdList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetSystemTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetSystemTimeLow
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetSystemTimeWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadCurrentPriority
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadExitStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadId
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadStackFreeSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadmanIdList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetThreadmanIdType
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetVTimerBase
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetVTimerBaseWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetVTimerTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelGetVTimerTimeWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelIcacheInvalidateAll
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelIcacheInvalidateRange
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelIsCpuIntrEnable
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelIsCpuIntrSuspended
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLibcClock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLibcGettimeofday
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLibcTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLoadExec
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLoadModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLoadModuleBufferUsbWlan
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLoadModuleByID
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelLoadModuleMs
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelMaxFreeMemSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelNotifyCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelPollEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelPollMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelPollSema
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelQueryModuleInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReceiveMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReceiveMbxCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReceiveMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReceiveMsgPipeCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferAlarmStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferCallbackStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferEventFlagStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferFplStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferGlobalProfiler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferMbxStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferMsgPipeStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferSemaStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferSystemStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferThreadEventHandlerStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferThreadProfiler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferThreadRunStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferThreadStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferVTimerStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReferVplStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelRegisterExitCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelRegisterSubIntrHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelRegisterThreadEventHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReleaseSubIntrHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReleaseThreadEventHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelReleaseWaitThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelResumeDispatchThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelResumeThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelRotateThreadReadyQueue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSelfStopUnloadModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSendMbx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSendMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSendMsgPipeCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetAlarm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetCompiledSdkVersion
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetSysClockAlarm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetVTimerHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetVTimerHandlerWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetVTimerTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSetVTimerTimeWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSignalSema
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSleepThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSleepThreadCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStartModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStartThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStartVTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStderr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStdin
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStdout
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStopModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStopUnloadSelfModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelStopVTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSuspendDispatchThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSuspendThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSysClock2USec
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelSysClock2USecWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTerminateDeleteThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTerminateThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTotalFreeMemSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTryAllocateFpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTryAllocateVpl
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTryReceiveMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelTrySendMsgPipe
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUSec2SysClock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUSec2SysClockWide
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUnloadModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMd5BlockInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMd5BlockResult
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMd5BlockUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMd5Digest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMt19937Init
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsMt19937UInt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsSha1BlockInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsSha1BlockResult
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsSha1BlockUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelUtilsSha1Digest
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelVolatileMemLock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelVolatileMemTryLock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelVolatileMemUnlock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitEventFlag
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitEventFlagCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitSema
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitSemaCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitThreadEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWaitThreadEndCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceKernelWakeupThread
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3CheckStreamDataNeeded
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3Decode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetBitRate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetInfoToAddStreamData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetLoopNum
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetMaxOutputSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetMp3ChannelNum
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetSamplingRate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3GetSumDecodedSample
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3Init
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3InitResource
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3NotifyAddStreamData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3ReleaseMp3Handle
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3ReserveMp3Handle
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3ResetPlayPosition
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3SetLoopNum
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMp3TermResource
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegAtracDecode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegAvcDecode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegAvcDecodeMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegAvcDecodeStop
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegBaseCscInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegBaseCscVme
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegBaseYCrCbCopyVme
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegCreate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegDelete
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegFinish
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegFlushAllStream
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegFreeAvcEsBuf
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegGetAtracAu
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegGetAvcAu
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegInitAu
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegMallocAvcEsBuf
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegQueryAtracEsSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegQueryMemSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegQueryStreamOffset
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegQueryStreamSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRegistStream
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRingbufferAvailableSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRingbufferConstruct
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRingbufferDestruct
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRingbufferPut
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegRingbufferQueryMemSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegUnRegistStream
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceMpegbaseBea18f91
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeCreateMaster
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeCreateReplica
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeDeleteMaster
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeDeleteReplica
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeUpdateMaster
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGameModeUpdateReplica
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGetPdpStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocGetPtpStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingAbortSendData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingCancelTarget
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingCancelTargetWithOpt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingCreate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingDelete
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingGetHelloOpt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingGetMembers
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingGetPoolMaxAlloc
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingGetPoolStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingSelectTarget
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingSendData
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingSetHelloOpt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingStop
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocMatchingTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPdpCreate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPdpDelete
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPdpRecv
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPdpSend
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpAccept
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpClose
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpConnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpFlush
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpListen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpOpen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpRecv
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocPtpSend
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlAddHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlConnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlCreate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlCreateEnterGameMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlDelHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlDisconnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlExitGameMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetAddrByName
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetAdhocId
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetGameModeInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetNameByAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetParameter
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetPeerInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetPeerList
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetScanInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlGetState
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlJoin
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlJoinEnterGameMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlScan
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetAdhocctlTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlAddHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlConnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlDelHandler
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlDisconnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlGetInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlGetState
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetApctlTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetEtherNtostr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetEtherStrton
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetFreeThreadinfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetGetLocalEtherAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetGetMallocStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetAccept
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetBind
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetClose
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetConnect
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetGetErrno
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetGetsockopt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetListen
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetRecv
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetRecvfrom
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetSend
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetSendto
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetSetsockopt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetShutdown
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetSocket
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInetTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverCreate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverDelete
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverStartAtoN
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverStartNtoA
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverStop
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetResolverTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetTerm
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceNetThreadAbort
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceOpenPSIDGetOpenPSID
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryChargingStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryElec
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryLifePercent
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryLifeTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryTemp
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBatteryVolt
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBusClockFrequency
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBusClockFrequencyFloat
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetBusClockFrequencyInt
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetCpuClockFrequency
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetCpuClockFrequencyFloat
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetCpuClockFrequencyInt
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerGetIdleTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIdleTimerDisable
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIdleTimerEnable
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIsBatteryCharging
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIsBatteryExist
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIsLowBattery
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerIsPowerOnline
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerLock
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerRegisterCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerRequestStandby
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerRequestSuspend
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerSetBusClockFrequency
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerSetClockFrequency
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerSetCpuClockFrequency
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerTick
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerUnlock
import io.github.kotlinmania.libc.psp.cinterop.libcPspScePowerUnregisterCallback
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegCloseCategory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegCloseRegistry
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegCreateKey
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegFlushCategory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegFlushRegistry
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeyInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeyInfoByName
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeyValue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeyValueByName
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeys
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegGetKeysNum
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegOpenCategory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegOpenRegistry
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegRemoveCategory
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegRemoveRegistry
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRegSetKeyValue
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcCheckValid
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcCompareTick
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcConvertLocalTimeToUTC
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcConvertUtcToLocalTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcFormatRFC2822
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcFormatRFC2822LocalTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcFormatRFC3339
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcFormatRFC3339LocalTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetCurrentClock
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetCurrentClockLocalTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetCurrentTick
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetDayOfWeek
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetDaysInMonth
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetDosTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetTick
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetTickResolution
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetTime64T
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetTimeT
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcGetWin32FileTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcIsLeapYear
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcParseDateTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcParseRFC3339
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcSetDosTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcSetTick
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcSetTime64T
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcSetTimeT
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcSetWin32FileTime
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddDays
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddHours
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddMicroseconds
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddMinutes
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddMonths
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddSeconds
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddTicks
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddWeeks
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceRtcTickAddYears
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceSslEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceSslGetUsedMemoryCurrent
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceSslGetUsedMemoryMax
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceSslInit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdActivate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdCancelWaitDriveStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdCheckMedium
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdDeactivate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdGetDiscInfo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdGetDriveStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdGetErrorStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdRegisterUMDCallBack
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdReplacePermit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdReplaceProhibit
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdUnRegisterUMDCallBack
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdWaitDriveStat
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdWaitDriveStatCB
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUmdWaitDriveStatWithTimer
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbActivate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamAutoImageReverseSW
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetAutoImageReverseState
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetBrightness
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetContrast
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetEvLevel
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetImageEffectMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetLensDirection
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetReadVideoFrameSize
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetReverseMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetSaturation
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetSharpness
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamGetZoom
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamPollReadVideoFrameEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamReadVideoFrame
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamReadVideoFrameBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetBrightness
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetContrast
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetEvLevel
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetImageEffectMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetReverseMode
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetSaturation
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetSharpness
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetZoom
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetupStill
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetupStillEx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetupVideo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamSetupVideoEx
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStartVideo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillCancelInput
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillGetInputLength
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillInput
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillInputBlocking
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillPollInputEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStillWaitInputEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamStopVideo
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbCamWaitReadVideoFrameEnd
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbDeactivate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbGetDrvState
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbGetState
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbStop
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbstorBootRegisterNotify
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbstorBootSetCapacity
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUsbstorBootUnregisterNotify
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityCheckNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityCopyNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityCreateNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityDeleteNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGameSharingGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGameSharingInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGameSharingShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGameSharingUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGetNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGetSystemParamInt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityGetSystemParamString
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityHtmlViewerGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityHtmlViewerInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityHtmlViewerShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityHtmlViewerUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityLoadAvModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityLoadModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityLoadNetModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityLoadUsbModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityMsgDialogAbort
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityMsgDialogGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityMsgDialogInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityMsgDialogShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityMsgDialogUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityNetconfGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityNetconfInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityNetconfShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityNetconfUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityOskGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityOskInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityOskShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityOskUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySavedataGetStatus
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySavedataInitStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySavedataShutdownStart
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySavedataUpdate
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySetNetParam
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySetSystemParamInt
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilitySetSystemParamString
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityUnloadAvModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityUnloadModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityUnloadNetModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceUtilityUnloadUsbModule
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceWlanDevAttach
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceWlanDevDetach
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceWlanDevIsPowerOn
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceWlanGetEtherAddr
import io.github.kotlinmania.libc.psp.cinterop.libcPspSceWlanGetSwitchState
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun sceAudioChReserve(channel: Int, sampleCount: Int, format: AudioFormat): Int =
    libcPspSceAudioChReserve(channel, sampleCount, format.toUInt())

public actual fun sceAudioChRelease(channel: Int): Int =
    libcPspSceAudioChRelease(channel)

public actual fun sceAudioOutput(channel: Int, vol: Int, buf: MutPtr): Int =
    libcPspSceAudioOutput(channel, vol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioOutputBlocking(channel: Int, vol: Int, buf: MutPtr): Int =
    libcPspSceAudioOutputBlocking(channel, vol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioOutputPanned(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    libcPspSceAudioOutputPanned(channel, leftVol, rightVol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioOutputPannedBlocking(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    libcPspSceAudioOutputPannedBlocking(channel, leftVol, rightVol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioGetChannelRestLen(channel: Int): Int =
    libcPspSceAudioGetChannelRestLen(channel)

public actual fun sceAudioGetChannelRestLength(channel: Int): Int =
    libcPspSceAudioGetChannelRestLength(channel)

public actual fun sceAudioSetChannelDataLen(channel: Int, sampleCount: Int): Int =
    libcPspSceAudioSetChannelDataLen(channel, sampleCount)

public actual fun sceAudioChangeChannelConfig(channel: Int, format: AudioFormat): Int =
    libcPspSceAudioChangeChannelConfig(channel, format.toUInt())

public actual fun sceAudioChangeChannelVolume(channel: Int, leftVol: Int, rightVol: Int): Int =
    libcPspSceAudioChangeChannelVolume(channel, leftVol, rightVol)

public actual fun sceAudioOutput2Reserve(sampleCount: Int): Int =
    libcPspSceAudioOutput2Reserve(sampleCount)

public actual fun sceAudioOutput2Release(): Int =
    libcPspSceAudioOutput2Release()

public actual fun sceAudioOutput2ChangeLength(sampleCount: Int): Int =
    libcPspSceAudioOutput2ChangeLength(sampleCount)

public actual fun sceAudioOutput2OutputBlocking(vol: Int, buf: MutPtr): Int =
    libcPspSceAudioOutput2OutputBlocking(vol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioOutput2GetRestSample(): Int =
    libcPspSceAudioOutput2GetRestSample()

public actual fun sceAudioSRCChReserve(sampleCount: Int, freq: AudioOutputFrequency, channels: Int): Int =
    libcPspSceAudioSRCChReserve(sampleCount, freq.toInt(), channels)

public actual fun sceAudioSRCChRelease(): Int =
    libcPspSceAudioSRCChRelease()

public actual fun sceAudioSRCOutputBlocking(vol: Int, buf: MutPtr): Int =
    libcPspSceAudioSRCOutputBlocking(vol, buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioInputInit(unknown1: Int, gain: Int, unknown2: Int): Int =
    libcPspSceAudioInputInit(unknown1, gain, unknown2)

public actual fun sceAudioInputInitEx(params: MutPtr): Int =
    libcPspSceAudioInputInitEx(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceAudioInputBlocking(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    libcPspSceAudioInputBlocking(sampleCount, freq.toInt(), buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceAudioInput(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    libcPspSceAudioInput(sampleCount, freq.toInt(), buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceAudioGetInputLength(): Int =
    libcPspSceAudioGetInputLength()

public actual fun sceAudioWaitInputEnd(): Int =
    libcPspSceAudioWaitInputEnd()

public actual fun sceAudioPollInputEnd(): Int =
    libcPspSceAudioPollInputEnd()

public actual fun sceAtracGetAtracID(uiCodecType: UInt): Int =
    libcPspSceAtracGetAtracID(uiCodecType)

public actual fun sceAtracSetDataAndGetID(buf: MutPtr, bufsize: Usize): Int =
    libcPspSceAtracSetDataAndGetID(buf.rawAddress.toCPointer<ByteVar>(), bufsize.toULong())

public actual fun sceAtracDecodeData(atracId: Int, outSamples: MutPtr, outN: MutPtr, outEnd: MutPtr, outRemainFrame: MutPtr): Int =
    libcPspSceAtracDecodeData(atracId, outSamples.rawAddress.toCPointer<ByteVar>(), outN.rawAddress.toCPointer<ByteVar>(), outEnd.rawAddress.toCPointer<ByteVar>(), outRemainFrame.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetRemainFrame(atracId: Int, outRemainFrame: MutPtr): Int =
    libcPspSceAtracGetRemainFrame(atracId, outRemainFrame.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetStreamDataInfo(atracId: Int, writePointer: MutPtr, availableBytes: MutPtr, readOffset: MutPtr): Int =
    libcPspSceAtracGetStreamDataInfo(atracId, writePointer.rawAddress.toCPointer<ByteVar>(), availableBytes.rawAddress.toCPointer<ByteVar>(), readOffset.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracAddStreamData(atracId: Int, bytesToAdd: UInt): Int =
    libcPspSceAtracAddStreamData(atracId, bytesToAdd)

public actual fun sceAtracGetBitrate(atracId: Int, outBitrate: MutPtr): Int =
    libcPspSceAtracGetBitrate(atracId, outBitrate.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracSetLoopNum(atracId: Int, nloops: Int): Int =
    libcPspSceAtracSetLoopNum(atracId, nloops)

public actual fun sceAtracReleaseAtracID(atracId: Int): Int =
    libcPspSceAtracReleaseAtracID(atracId)

public actual fun sceAtracGetNextSample(atracId: Int, outN: MutPtr): Int =
    libcPspSceAtracGetNextSample(atracId, outN.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetMaxSample(atracId: Int, outMax: MutPtr): Int =
    libcPspSceAtracGetMaxSample(atracId, outMax.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetBufferInfoForReseting(atracId: Int, uiSample: UInt, pbufferInfo: MutPtr): Int =
    libcPspSceAtracGetBufferInfoForReseting(atracId, uiSample, pbufferInfo.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetChannel(atracId: Int, puiChannel: MutPtr): Int =
    libcPspSceAtracGetChannel(atracId, puiChannel.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetInternalErrorInfo(atracId: Int, piResult: MutPtr): Int =
    libcPspSceAtracGetInternalErrorInfo(atracId, piResult.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetLoopStatus(atracId: Int, piLoopNum: MutPtr, puiLoopStatus: MutPtr): Int =
    libcPspSceAtracGetLoopStatus(atracId, piLoopNum.rawAddress.toCPointer<ByteVar>(), puiLoopStatus.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetNextDecodePosition(atracId: Int, puiSamplePosition: MutPtr): Int =
    libcPspSceAtracGetNextDecodePosition(atracId, puiSamplePosition.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetSecondBufferInfo(atracId: Int, puiPosition: MutPtr, puiDataByte: MutPtr): Int =
    libcPspSceAtracGetSecondBufferInfo(atracId, puiPosition.rawAddress.toCPointer<ByteVar>(), puiDataByte.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracGetSoundSample(atracId: Int, piEndSample: MutPtr, piLoopStartSample: MutPtr, piLoopEndSample: MutPtr): Int =
    libcPspSceAtracGetSoundSample(atracId, piEndSample.rawAddress.toCPointer<ByteVar>(), piLoopStartSample.rawAddress.toCPointer<ByteVar>(), piLoopEndSample.rawAddress.toCPointer<ByteVar>())

public actual fun sceAtracResetPlayPosition(atracId: Int, uiSample: UInt, uiWriteByteFirstBuf: UInt, uiWriteByteSecondBuf: UInt): Int =
    libcPspSceAtracResetPlayPosition(atracId, uiSample, uiWriteByteFirstBuf, uiWriteByteSecondBuf)

public actual fun sceAtracSetData(atracId: Int, pucBufferAddr: MutPtr, uiBufferByte: UInt): Int =
    libcPspSceAtracSetData(atracId, pucBufferAddr.rawAddress.toCPointer<ByteVar>(), uiBufferByte)

public actual fun sceAtracSetHalfwayBuffer(atracId: Int, pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    libcPspSceAtracSetHalfwayBuffer(atracId, pucBufferAddr.rawAddress.toCPointer<ByteVar>(), uiReadByte, uiBufferByte)

public actual fun sceAtracSetHalfwayBufferAndGetID(pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    libcPspSceAtracSetHalfwayBufferAndGetID(pucBufferAddr.rawAddress.toCPointer<ByteVar>(), uiReadByte, uiBufferByte)

public actual fun sceAtracSetSecondBuffer(atracId: Int, pucSecondBufferAddr: MutPtr, uiSecondBufferByte: UInt): Int =
    libcPspSceAtracSetSecondBuffer(atracId, pucSecondBufferAddr.rawAddress.toCPointer<ByteVar>(), uiSecondBufferByte)

public actual fun sceCtrlSetSamplingCycle(cycle: Int): Int =
    libcPspSceCtrlSetSamplingCycle(cycle)

public actual fun sceCtrlGetSamplingCycle(pcycle: MutPtr): Int =
    libcPspSceCtrlGetSamplingCycle(pcycle.rawAddress.toCPointer<ByteVar>())

public actual fun sceCtrlSetSamplingMode(mode: CtrlMode): Int =
    libcPspSceCtrlSetSamplingMode(mode.toUInt())

public actual fun sceCtrlGetSamplingMode(pmode: MutPtr): Int =
    libcPspSceCtrlGetSamplingMode(pmode.rawAddress.toCPointer<ByteVar>())

public actual fun sceCtrlPeekBufferPositive(padData: MutPtr, count: Int): Int =
    libcPspSceCtrlPeekBufferPositive(padData.rawAddress.toCPointer<ByteVar>(), count)

public actual fun sceCtrlPeekBufferNegative(padData: MutPtr, count: Int): Int =
    libcPspSceCtrlPeekBufferNegative(padData.rawAddress.toCPointer<ByteVar>(), count)

public actual fun sceCtrlReadBufferPositive(padData: MutPtr, count: Int): Int =
    libcPspSceCtrlReadBufferPositive(padData.rawAddress.toCPointer<ByteVar>(), count)

public actual fun sceCtrlReadBufferNegative(padData: MutPtr, count: Int): Int =
    libcPspSceCtrlReadBufferNegative(padData.rawAddress.toCPointer<ByteVar>(), count)

public actual fun sceCtrlPeekLatch(latchData: MutPtr): Int =
    libcPspSceCtrlPeekLatch(latchData.rawAddress.toCPointer<ByteVar>())

public actual fun sceCtrlReadLatch(latchData: MutPtr): Int =
    libcPspSceCtrlReadLatch(latchData.rawAddress.toCPointer<ByteVar>())

public actual fun sceCtrlSetIdleCancelThreshold(idlereset: Int, idleback: Int): Int =
    libcPspSceCtrlSetIdleCancelThreshold(idlereset, idleback)

public actual fun sceCtrlGetIdleCancelThreshold(idlereset: MutPtr, idleback: MutPtr): Int =
    libcPspSceCtrlGetIdleCancelThreshold(idlereset.rawAddress.toCPointer<ByteVar>(), idleback.rawAddress.toCPointer<ByteVar>())

public actual fun sceDisplaySetMode(mode: DisplayMode, width: Usize, height: Usize): UInt =
    libcPspSceDisplaySetMode(mode.toUInt(), width.toULong(), height.toULong())

public actual fun sceDisplayGetMode(pmode: MutPtr, pwidth: MutPtr, pheight: MutPtr): Int =
    libcPspSceDisplayGetMode(pmode.rawAddress.toCPointer<ByteVar>(), pwidth.rawAddress.toCPointer<ByteVar>(), pheight.rawAddress.toCPointer<ByteVar>())

public actual fun sceDisplaySetFrameBuf(topAddr: ConstPtr, bufferWidth: Usize, pixelFormat: DisplayPixelFormat, sync: DisplaySetBufSync): UInt =
    libcPspSceDisplaySetFrameBuf(topAddr.rawAddress.toCPointer<ByteVar>(), bufferWidth.toULong(), pixelFormat.toUInt(), sync.toUInt())

public actual fun sceDisplayGetFrameBuf(topAddr: MutPtr, bufferWidth: MutPtr, pixelFormat: MutPtr, sync: DisplaySetBufSync): Int =
    libcPspSceDisplayGetFrameBuf(topAddr.rawAddress.toCPointer<ByteVar>(), bufferWidth.rawAddress.toCPointer<ByteVar>(), pixelFormat.rawAddress.toCPointer<ByteVar>(), sync.toUInt())

public actual fun sceDisplayGetVcount(): UInt =
    libcPspSceDisplayGetVcount()

public actual fun sceDisplayWaitVblank(): Int =
    libcPspSceDisplayWaitVblank()

public actual fun sceDisplayWaitVblankCB(): Int =
    libcPspSceDisplayWaitVblankCB()

public actual fun sceDisplayWaitVblankStart(): Int =
    libcPspSceDisplayWaitVblankStart()

public actual fun sceDisplayWaitVblankStartCB(): Int =
    libcPspSceDisplayWaitVblankStartCB()

public actual fun sceDisplayGetAccumulatedHcount(): Int =
    libcPspSceDisplayGetAccumulatedHcount()

public actual fun sceDisplayGetCurrentHcount(): Int =
    libcPspSceDisplayGetCurrentHcount()

public actual fun sceDisplayGetFramePerSec(): Float =
    libcPspSceDisplayGetFramePerSec()

public actual fun sceDisplayIsForeground(): Int =
    libcPspSceDisplayIsForeground()

public actual fun sceDisplayIsVblank(): Int =
    libcPspSceDisplayIsVblank()

public actual fun sceGeEdramGetSize(): UInt =
    libcPspSceGeEdramGetSize()

public actual fun sceGeEdramGetAddr(): MutPtr =
    MutPtr(libcPspSceGeEdramGetAddr()?.toLong() ?: 0L)

public actual fun sceGeEdramSetAddrTranslation(width: Int): Int =
    libcPspSceGeEdramSetAddrTranslation(width)

public actual fun sceGeGetCmd(cmd: Int): UInt =
    libcPspSceGeGetCmd(cmd)

public actual fun sceGeGetMtx(type: GeMatrixType, matrix: MutPtr): Int =
    libcPspSceGeGetMtx(type.toInt(), matrix.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeGetStack(stackId: Int, stack: MutPtr): Int =
    libcPspSceGeGetStack(stackId, stack.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeSaveContext(context: MutPtr): Int =
    libcPspSceGeSaveContext(context.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeRestoreContext(context: ConstPtr): Int =
    libcPspSceGeRestoreContext(context.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeListEnQueue(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    libcPspSceGeListEnQueue(list.rawAddress.toCPointer<ByteVar>(), stall.rawAddress.toCPointer<ByteVar>(), cbid, arg.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeListEnQueueHead(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    libcPspSceGeListEnQueueHead(list.rawAddress.toCPointer<ByteVar>(), stall.rawAddress.toCPointer<ByteVar>(), cbid, arg.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeListDeQueue(qid: Int): Int =
    libcPspSceGeListDeQueue(qid)

public actual fun sceGeListUpdateStallAddr(qid: Int, stall: MutPtr): Int =
    libcPspSceGeListUpdateStallAddr(qid, stall.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeListSync(qid: Int, syncType: Int): GeListState =
    GeListState.fromValue(libcPspSceGeListSync(qid, syncType))

public actual fun sceGeDrawSync(syncType: Int): GeListState =
    GeListState.fromValue(libcPspSceGeDrawSync(syncType))

public actual fun sceGeBreak(mode: Int, pParam: MutPtr): Int =
    libcPspSceGeBreak(mode, pParam.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeContinue(): Int =
    libcPspSceGeContinue()

public actual fun sceGeSetCallback(cb: MutPtr): Int =
    libcPspSceGeSetCallback(cb.rawAddress.toCPointer<ByteVar>())

public actual fun sceGeUnsetCallback(cbid: Int): Int =
    libcPspSceGeUnsetCallback(cbid)

public actual fun sceKernelExitGame() {
    libcPspSceKernelExitGame()
}

public actual fun sceKernelRegisterExitCallback(id: SceUid): Int =
    libcPspSceKernelRegisterExitCallback(id.value)

public actual fun sceKernelLoadExec(file: ConstPtr, param: MutPtr): Int =
    libcPspSceKernelLoadExec(file.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelAllocPartitionMemory(partition: SceSysMemPartitionId, name: ConstPtr, type: SceSysMemBlockTypes, size: UInt, addr: MutPtr): SceUid =
    SceUid(libcPspSceKernelAllocPartitionMemory(partition.toInt(), name.rawAddress.toCPointer<ByteVar>(), type.toInt(), size, addr.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelGetBlockHeadAddr(blockid: SceUid): MutPtr =
    MutPtr(libcPspSceKernelGetBlockHeadAddr(blockid.value)?.toLong() ?: 0L)

public actual fun sceKernelFreePartitionMemory(blockid: SceUid): Int =
    libcPspSceKernelFreePartitionMemory(blockid.value)

public actual fun sceKernelTotalFreeMemSize(): Usize =
    libcPspSceKernelTotalFreeMemSize().toUsize()

public actual fun sceKernelMaxFreeMemSize(): Usize =
    libcPspSceKernelMaxFreeMemSize().toUsize()

public actual fun sceKernelDevkitVersion(): UInt =
    libcPspSceKernelDevkitVersion()

public actual fun sceKernelSetCompiledSdkVersion(version: UInt): Int =
    libcPspSceKernelSetCompiledSdkVersion(version)

public actual fun sceKernelGetCompiledSdkVersion(): UInt =
    libcPspSceKernelGetCompiledSdkVersion()

public actual fun sceKernelLibcTime(t: MutPtr): Int =
    libcPspSceKernelLibcTime(t.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelLibcClock(): UInt =
    libcPspSceKernelLibcClock()

public actual fun sceKernelLibcGettimeofday(tp: MutPtr, tzp: MutPtr): Int =
    libcPspSceKernelLibcGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tzp.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDcacheWritebackAll() {
    libcPspSceKernelDcacheWritebackAll()
}

public actual fun sceKernelDcacheWritebackInvalidateAll() {
    libcPspSceKernelDcacheWritebackInvalidateAll()
}

public actual fun sceKernelDcacheWritebackRange(p: ConstPtr, size: UInt) {
    libcPspSceKernelDcacheWritebackRange(p.rawAddress.toCPointer<ByteVar>(), size)
}

public actual fun sceKernelDcacheWritebackInvalidateRange(p: ConstPtr, size: UInt) {
    libcPspSceKernelDcacheWritebackInvalidateRange(p.rawAddress.toCPointer<ByteVar>(), size)
}

public actual fun sceKernelDcacheInvalidateRange(p: ConstPtr, size: UInt) {
    libcPspSceKernelDcacheInvalidateRange(p.rawAddress.toCPointer<ByteVar>(), size)
}

public actual fun sceKernelIcacheInvalidateAll() {
    libcPspSceKernelIcacheInvalidateAll()
}

public actual fun sceKernelIcacheInvalidateRange(p: ConstPtr, size: UInt) {
    libcPspSceKernelIcacheInvalidateRange(p.rawAddress.toCPointer<ByteVar>(), size)
}

public actual fun sceKernelUtilsMt19937Init(ctx: MutPtr, seed: UInt): Int =
    libcPspSceKernelUtilsMt19937Init(ctx.rawAddress.toCPointer<ByteVar>(), seed)

public actual fun sceKernelUtilsMt19937UInt(ctx: MutPtr): UInt =
    libcPspSceKernelUtilsMt19937UInt(ctx.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsMd5Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    libcPspSceKernelUtilsMd5Digest(data.rawAddress.toCPointer<ByteVar>(), size, digest.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsMd5BlockInit(ctx: MutPtr): Int =
    libcPspSceKernelUtilsMd5BlockInit(ctx.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsMd5BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    libcPspSceKernelUtilsMd5BlockUpdate(ctx.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceKernelUtilsMd5BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    libcPspSceKernelUtilsMd5BlockResult(ctx.rawAddress.toCPointer<ByteVar>(), digest.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsSha1Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    libcPspSceKernelUtilsSha1Digest(data.rawAddress.toCPointer<ByteVar>(), size, digest.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsSha1BlockInit(ctx: MutPtr): Int =
    libcPspSceKernelUtilsSha1BlockInit(ctx.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUtilsSha1BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    libcPspSceKernelUtilsSha1BlockUpdate(ctx.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceKernelUtilsSha1BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    libcPspSceKernelUtilsSha1BlockResult(ctx.rawAddress.toCPointer<ByteVar>(), digest.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelRegisterSubIntrHandler(intNo: Int, no: Int, handler: MutPtr, arg: MutPtr): Int =
    libcPspSceKernelRegisterSubIntrHandler(intNo, no, handler.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReleaseSubIntrHandler(intNo: Int, no: Int): Int =
    libcPspSceKernelReleaseSubIntrHandler(intNo, no)

public actual fun sceKernelEnableSubIntr(intNo: Int, no: Int): Int =
    libcPspSceKernelEnableSubIntr(intNo, no)

public actual fun sceKernelDisableSubIntr(intNo: Int, no: Int): Int =
    libcPspSceKernelDisableSubIntr(intNo, no)

public actual fun queryIntrHandlerInfo(intrCode: SceUid, subIntrCode: SceUid, data: MutPtr): Int =
    libcPspQueryIntrHandlerInfo(intrCode.value, subIntrCode.value, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCpuSuspendIntr(): UInt =
    libcPspSceKernelCpuSuspendIntr()

public actual fun sceKernelCpuResumeIntr(flags: UInt) {
    libcPspSceKernelCpuResumeIntr(flags)
}

public actual fun sceKernelCpuResumeIntrWithSync(flags: UInt) {
    libcPspSceKernelCpuResumeIntrWithSync(flags)
}

public actual fun sceKernelIsCpuIntrSuspended(flags: UInt): Int =
    libcPspSceKernelIsCpuIntrSuspended(flags)

public actual fun sceKernelIsCpuIntrEnable(): Int =
    libcPspSceKernelIsCpuIntrEnable()

public actual fun sceKernelLoadModule(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelLoadModule(path.rawAddress.toCPointer<ByteVar>(), flags, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelLoadModuleMs(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelLoadModuleMs(path.rawAddress.toCPointer<ByteVar>(), flags, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelLoadModuleByID(fid: SceUid, flags: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelLoadModuleByID(fid.value, flags, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelLoadModuleBufferUsbWlan(bufSize: Usize, buf: MutPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelLoadModuleBufferUsbWlan(bufSize.toULong(), buf.rawAddress.toCPointer<ByteVar>(), flags, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelStartModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    libcPspSceKernelStartModule(modId.value, argSize.toULong(), argp.rawAddress.toCPointer<ByteVar>(), status.rawAddress.toCPointer<ByteVar>(), option.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelStopModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    libcPspSceKernelStopModule(modId.value, argSize.toULong(), argp.rawAddress.toCPointer<ByteVar>(), status.rawAddress.toCPointer<ByteVar>(), option.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUnloadModule(modId: SceUid): Int =
    libcPspSceKernelUnloadModule(modId.value)

public actual fun sceKernelSelfStopUnloadModule(unknown: Int, argSize: Usize, argp: MutPtr): Int =
    libcPspSceKernelSelfStopUnloadModule(unknown, argSize.toULong(), argp.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelStopUnloadSelfModule(argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    libcPspSceKernelStopUnloadSelfModule(argSize.toULong(), argp.rawAddress.toCPointer<ByteVar>(), status.rawAddress.toCPointer<ByteVar>(), option.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelQueryModuleInfo(modId: SceUid, info: MutPtr): Int =
    libcPspSceKernelQueryModuleInfo(modId.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelGetModuleIdList(readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    libcPspSceKernelGetModuleIdList(readBuf.rawAddress.toCPointer<ByteVar>(), readBufSize, idCount.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelVolatileMemLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    libcPspSceKernelVolatileMemLock(unk, ptr.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelVolatileMemTryLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    libcPspSceKernelVolatileMemTryLock(unk, ptr.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelVolatileMemUnlock(unk: Int): Int =
    libcPspSceKernelVolatileMemUnlock(unk)

public actual fun sceKernelStdin(): SceUid =
    SceUid(libcPspSceKernelStdin())

public actual fun sceKernelStdout(): SceUid =
    SceUid(libcPspSceKernelStdout())

public actual fun sceKernelStderr(): SceUid =
    SceUid(libcPspSceKernelStderr())

public actual fun sceKernelGetThreadmanIdType(uid: SceUid): SceKernelIdListType =
    SceKernelIdListType.fromValue(libcPspSceKernelGetThreadmanIdType(uid.value))

public actual fun sceKernelCreateThread(name: ConstPtr, entry: CFnPtr, initPriority: Int, stackSize: Int, attr: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateThread(name.rawAddress.toCPointer<ByteVar>(), entry.rawAddress.toCPointer<ByteVar>(), initPriority, stackSize, attr, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteThread(thid: SceUid): Int =
    libcPspSceKernelDeleteThread(thid.value)

public actual fun sceKernelStartThread(id: SceUid, argLen: Usize, argP: MutPtr): Int =
    libcPspSceKernelStartThread(id.value, argLen.toULong(), argP.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelExitThread(status: Int): Int =
    libcPspSceKernelExitThread(status)

public actual fun sceKernelExitDeleteThread(status: Int): Int =
    libcPspSceKernelExitDeleteThread(status)

public actual fun sceKernelTerminateThread(thid: SceUid): Int =
    libcPspSceKernelTerminateThread(thid.value)

public actual fun sceKernelTerminateDeleteThread(thid: SceUid): Int =
    libcPspSceKernelTerminateDeleteThread(thid.value)

public actual fun sceKernelSuspendDispatchThread(): Int =
    libcPspSceKernelSuspendDispatchThread()

public actual fun sceKernelResumeDispatchThread(state: Int): Int =
    libcPspSceKernelResumeDispatchThread(state)

public actual fun sceKernelSleepThread(): Int =
    libcPspSceKernelSleepThread()

public actual fun sceKernelSleepThreadCB(): Int =
    libcPspSceKernelSleepThreadCB()

public actual fun sceKernelWakeupThread(thid: SceUid): Int =
    libcPspSceKernelWakeupThread(thid.value)

public actual fun sceKernelCancelWakeupThread(thid: SceUid): Int =
    libcPspSceKernelCancelWakeupThread(thid.value)

public actual fun sceKernelSuspendThread(thid: SceUid): Int =
    libcPspSceKernelSuspendThread(thid.value)

public actual fun sceKernelResumeThread(thid: SceUid): Int =
    libcPspSceKernelResumeThread(thid.value)

public actual fun sceKernelWaitThreadEnd(thid: SceUid, timeout: MutPtr): Int =
    libcPspSceKernelWaitThreadEnd(thid.value, timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelWaitThreadEndCB(thid: SceUid, timeout: MutPtr): Int =
    libcPspSceKernelWaitThreadEndCB(thid.value, timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDelayThread(delay: UInt): Int =
    libcPspSceKernelDelayThread(delay)

public actual fun sceKernelDelayThreadCB(delay: UInt): Int =
    libcPspSceKernelDelayThreadCB(delay)

public actual fun sceKernelDelaySysClockThread(delay: MutPtr): Int =
    libcPspSceKernelDelaySysClockThread(delay.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDelaySysClockThreadCB(delay: MutPtr): Int =
    libcPspSceKernelDelaySysClockThreadCB(delay.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelChangeCurrentThreadAttr(unknown: Int, attr: Int): Int =
    libcPspSceKernelChangeCurrentThreadAttr(unknown, attr)

public actual fun sceKernelChangeThreadPriority(thid: SceUid, priority: Int): Int =
    libcPspSceKernelChangeThreadPriority(thid.value, priority)

public actual fun sceKernelRotateThreadReadyQueue(priority: Int): Int =
    libcPspSceKernelRotateThreadReadyQueue(priority)

public actual fun sceKernelReleaseWaitThread(thid: SceUid): Int =
    libcPspSceKernelReleaseWaitThread(thid.value)

public actual fun sceKernelGetThreadId(): Int =
    libcPspSceKernelGetThreadId()

public actual fun sceKernelGetThreadCurrentPriority(): Int =
    libcPspSceKernelGetThreadCurrentPriority()

public actual fun sceKernelGetThreadExitStatus(thid: SceUid): Int =
    libcPspSceKernelGetThreadExitStatus(thid.value)

public actual fun sceKernelCheckThreadStack(): Int =
    libcPspSceKernelCheckThreadStack()

public actual fun sceKernelGetThreadStackFreeSize(thid: SceUid): Int =
    libcPspSceKernelGetThreadStackFreeSize(thid.value)

public actual fun sceKernelReferThreadStatus(thid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferThreadStatus(thid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferThreadRunStatus(thid: SceUid, status: MutPtr): Int =
    libcPspSceKernelReferThreadRunStatus(thid.value, status.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateSema(name: ConstPtr, attr: UInt, initVal: Int, maxVal: Int, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateSema(name.rawAddress.toCPointer<ByteVar>(), attr, initVal, maxVal, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteSema(semaId: SceUid): Int =
    libcPspSceKernelDeleteSema(semaId.value)

public actual fun sceKernelSignalSema(semaId: SceUid, signal: Int): Int =
    libcPspSceKernelSignalSema(semaId.value, signal)

public actual fun sceKernelWaitSema(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    libcPspSceKernelWaitSema(semaId.value, signal, timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelWaitSemaCB(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    libcPspSceKernelWaitSemaCB(semaId.value, signal, timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelPollSema(semaId: SceUid, signal: Int): Int =
    libcPspSceKernelPollSema(semaId.value, signal)

public actual fun sceKernelReferSemaStatus(semaId: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferSemaStatus(semaId.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateEventFlag(name: ConstPtr, attr: Int, bits: Int, opt: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateEventFlag(name.rawAddress.toCPointer<ByteVar>(), attr, bits, opt.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelSetEventFlag(evId: SceUid, bits: UInt): Int =
    libcPspSceKernelSetEventFlag(evId.value, bits)

public actual fun sceKernelClearEventFlag(evId: SceUid, bits: UInt): Int =
    libcPspSceKernelClearEventFlag(evId.value, bits)

public actual fun sceKernelPollEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr): Int =
    libcPspSceKernelPollEventFlag(evId.value, bits, wait, outBits.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelWaitEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelWaitEventFlag(evId.value, bits, wait, outBits.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelWaitEventFlagCB(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelWaitEventFlagCB(evId.value, bits, wait, outBits.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDeleteEventFlag(evId: SceUid): Int =
    libcPspSceKernelDeleteEventFlag(evId.value)

public actual fun sceKernelReferEventFlagStatus(event: SceUid, status: MutPtr): Int =
    libcPspSceKernelReferEventFlagStatus(event.value, status.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateMbx(name: ConstPtr, attr: UInt, option: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateMbx(name.rawAddress.toCPointer<ByteVar>(), attr, option.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteMbx(mbxId: SceUid): Int =
    libcPspSceKernelDeleteMbx(mbxId.value)

public actual fun sceKernelSendMbx(mbxId: SceUid, message: MutPtr): Int =
    libcPspSceKernelSendMbx(mbxId.value, message.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReceiveMbx(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelReceiveMbx(mbxId.value, message.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReceiveMbxCB(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelReceiveMbxCB(mbxId.value, message.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelPollMbx(mbxId: SceUid, pmessage: MutPtr): Int =
    libcPspSceKernelPollMbx(mbxId.value, pmessage.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCancelReceiveMbx(mbxId: SceUid, num: MutPtr): Int =
    libcPspSceKernelCancelReceiveMbx(mbxId.value, num.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferMbxStatus(mbxId: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferMbxStatus(mbxId.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelSetAlarm(clock: UInt, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(libcPspSceKernelSetAlarm(clock, handler.rawAddress.toCPointer<ByteVar>(), common.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelSetSysClockAlarm(clock: MutPtr, handler: MutPtr, common: MutPtr): SceUid =
    SceUid(libcPspSceKernelSetSysClockAlarm(clock.rawAddress.toCPointer<ByteVar>(), handler.rawAddress.toCPointer<ByteVar>(), common.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelCancelAlarm(alarmId: SceUid): Int =
    libcPspSceKernelCancelAlarm(alarmId.value)

public actual fun sceKernelReferAlarmStatus(alarmId: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferAlarmStatus(alarmId.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateCallback(name: ConstPtr, func: CFnPtr, arg: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateCallback(name.rawAddress.toCPointer<ByteVar>(), func.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelReferCallbackStatus(cb: SceUid, status: MutPtr): Int =
    libcPspSceKernelReferCallbackStatus(cb.value, status.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDeleteCallback(cb: SceUid): Int =
    libcPspSceKernelDeleteCallback(cb.value)

public actual fun sceKernelNotifyCallback(cb: SceUid, arg2: Int): Int =
    libcPspSceKernelNotifyCallback(cb.value, arg2)

public actual fun sceKernelCancelCallback(cb: SceUid): Int =
    libcPspSceKernelCancelCallback(cb.value)

public actual fun sceKernelGetCallbackCount(cb: SceUid): Int =
    libcPspSceKernelGetCallbackCount(cb.value)

public actual fun sceKernelCheckCallback(): Int =
    libcPspSceKernelCheckCallback()

public actual fun sceKernelGetThreadmanIdList(type: SceKernelIdListType, readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    libcPspSceKernelGetThreadmanIdList(type.toUInt(), readBuf.rawAddress.toCPointer<ByteVar>(), readBufSize, idCount.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferSystemStatus(status: MutPtr): Int =
    libcPspSceKernelReferSystemStatus(status.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateMsgPipe(name: ConstPtr, part: Int, attr: Int, unk1: MutPtr, opt: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateMsgPipe(name.rawAddress.toCPointer<ByteVar>(), part, attr, unk1.rawAddress.toCPointer<ByteVar>(), opt.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteMsgPipe(uid: SceUid): Int =
    libcPspSceKernelDeleteMsgPipe(uid.value)

public actual fun sceKernelSendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelSendMsgPipe(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelSendMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelSendMsgPipeCB(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelTrySendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    libcPspSceKernelTrySendMsgPipe(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelReceiveMsgPipe(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReceiveMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelReceiveMsgPipeCB(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelTryReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    libcPspSceKernelTryReceiveMsgPipe(uid.value, message.rawAddress.toCPointer<ByteVar>(), size, unk1, unk2.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCancelMsgPipe(uid: SceUid, send: MutPtr, recv: MutPtr): Int =
    libcPspSceKernelCancelMsgPipe(uid.value, send.rawAddress.toCPointer<ByteVar>(), recv.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferMsgPipeStatus(uid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferMsgPipeStatus(uid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateVpl(name: ConstPtr, part: Int, attr: Int, size: UInt, opt: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateVpl(name.rawAddress.toCPointer<ByteVar>(), part, attr, size, opt.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteVpl(uid: SceUid): Int =
    libcPspSceKernelDeleteVpl(uid.value)

public actual fun sceKernelAllocateVpl(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelAllocateVpl(uid.value, size, data.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelAllocateVplCB(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelAllocateVplCB(uid.value, size, data.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelTryAllocateVpl(uid: SceUid, size: UInt, data: MutPtr): Int =
    libcPspSceKernelTryAllocateVpl(uid.value, size, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelFreeVpl(uid: SceUid, data: MutPtr): Int =
    libcPspSceKernelFreeVpl(uid.value, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCancelVpl(uid: SceUid, num: MutPtr): Int =
    libcPspSceKernelCancelVpl(uid.value, num.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferVplStatus(uid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferVplStatus(uid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCreateFpl(name: ConstPtr, part: Int, attr: Int, size: UInt, blocks: UInt, opt: MutPtr): Int =
    libcPspSceKernelCreateFpl(name.rawAddress.toCPointer<ByteVar>(), part, attr, size, blocks, opt.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelDeleteFpl(uid: SceUid): Int =
    libcPspSceKernelDeleteFpl(uid.value)

public actual fun sceKernelAllocateFpl(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelAllocateFpl(uid.value, data.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelAllocateFplCB(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    libcPspSceKernelAllocateFplCB(uid.value, data.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelTryAllocateFpl(uid: SceUid, data: MutPtr): Int =
    libcPspSceKernelTryAllocateFpl(uid.value, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelFreeFpl(uid: SceUid, data: MutPtr): Int =
    libcPspSceKernelFreeFpl(uid.value, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCancelFpl(uid: SceUid, pnum: MutPtr): Int =
    libcPspSceKernelCancelFpl(uid.value, pnum.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferFplStatus(uid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferFplStatus(uid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUSec2SysClock(usec: UInt, clock: MutPtr): Int =
    libcPspSceKernelUSec2SysClock(usec, clock.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelUSec2SysClockWide(usec: UInt): Long =
    libcPspSceKernelUSec2SysClockWide(usec)

public actual fun sceKernelSysClock2USec(clock: MutPtr, low: MutPtr, high: MutPtr): Int =
    libcPspSceKernelSysClock2USec(clock.rawAddress.toCPointer<ByteVar>(), low.rawAddress.toCPointer<ByteVar>(), high.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelSysClock2USecWide(clock: Long, low: MutPtr, high: MutPtr): Int =
    libcPspSceKernelSysClock2USecWide(clock, low.rawAddress.toCPointer<ByteVar>(), high.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelGetSystemTime(time: MutPtr): Int =
    libcPspSceKernelGetSystemTime(time.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelGetSystemTimeWide(): Long =
    libcPspSceKernelGetSystemTimeWide()

public actual fun sceKernelGetSystemTimeLow(): UInt =
    libcPspSceKernelGetSystemTimeLow()

public actual fun sceKernelCreateVTimer(name: ConstPtr, opt: MutPtr): SceUid =
    SceUid(libcPspSceKernelCreateVTimer(name.rawAddress.toCPointer<ByteVar>(), opt.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelDeleteVTimer(uid: SceUid): Int =
    libcPspSceKernelDeleteVTimer(uid.value)

public actual fun sceKernelGetVTimerBase(uid: SceUid, base: MutPtr): Int =
    libcPspSceKernelGetVTimerBase(uid.value, base.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelGetVTimerBaseWide(uid: SceUid): Long =
    libcPspSceKernelGetVTimerBaseWide(uid.value)

public actual fun sceKernelGetVTimerTime(uid: SceUid, time: MutPtr): Int =
    libcPspSceKernelGetVTimerTime(uid.value, time.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelGetVTimerTimeWide(uid: SceUid): Long =
    libcPspSceKernelGetVTimerTimeWide(uid.value)

public actual fun sceKernelSetVTimerTime(uid: SceUid, time: MutPtr): Int =
    libcPspSceKernelSetVTimerTime(uid.value, time.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelSetVTimerTimeWide(uid: SceUid, time: Long): Long =
    libcPspSceKernelSetVTimerTimeWide(uid.value, time)

public actual fun sceKernelStartVTimer(uid: SceUid): Int =
    libcPspSceKernelStartVTimer(uid.value)

public actual fun sceKernelStopVTimer(uid: SceUid): Int =
    libcPspSceKernelStopVTimer(uid.value)

public actual fun sceKernelSetVTimerHandler(uid: SceUid, time: MutPtr, handler: CFnPtr, common: MutPtr): Int =
    libcPspSceKernelSetVTimerHandler(uid.value, time.rawAddress.toCPointer<ByteVar>(), handler.rawAddress.toCPointer<ByteVar>(), common.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelSetVTimerHandlerWide(uid: SceUid, time: Long, handler: CFnPtr, common: MutPtr): Int =
    libcPspSceKernelSetVTimerHandlerWide(uid.value, time, handler.rawAddress.toCPointer<ByteVar>(), common.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelCancelVTimerHandler(uid: SceUid): Int =
    libcPspSceKernelCancelVTimerHandler(uid.value)

public actual fun sceKernelReferVTimerStatus(uid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferVTimerStatus(uid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelRegisterThreadEventHandler(name: ConstPtr, threadId: SceUid, mask: Int, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(libcPspSceKernelRegisterThreadEventHandler(name.rawAddress.toCPointer<ByteVar>(), threadId.value, mask, handler.rawAddress.toCPointer<ByteVar>(), common.rawAddress.toCPointer<ByteVar>()))

public actual fun sceKernelReleaseThreadEventHandler(uid: SceUid): Int =
    libcPspSceKernelReleaseThreadEventHandler(uid.value)

public actual fun sceKernelReferThreadEventHandlerStatus(uid: SceUid, info: MutPtr): Int =
    libcPspSceKernelReferThreadEventHandlerStatus(uid.value, info.rawAddress.toCPointer<ByteVar>())

public actual fun sceKernelReferThreadProfiler(): MutPtr =
    MutPtr(libcPspSceKernelReferThreadProfiler()?.toLong() ?: 0L)

public actual fun sceKernelReferGlobalProfiler(): MutPtr =
    MutPtr(libcPspSceKernelReferGlobalProfiler()?.toLong() ?: 0L)

public actual fun sceUsbStart(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    libcPspSceUsbStart(driverName.rawAddress.toCPointer<ByteVar>(), size, args.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbStop(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    libcPspSceUsbStop(driverName.rawAddress.toCPointer<ByteVar>(), size, args.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbActivate(pid: UInt): Int =
    libcPspSceUsbActivate(pid)

public actual fun sceUsbDeactivate(pid: UInt): Int =
    libcPspSceUsbDeactivate(pid)

public actual fun sceUsbGetState(): Int =
    libcPspSceUsbGetState()

public actual fun sceUsbGetDrvState(driverName: ConstPtr): Int =
    libcPspSceUsbGetDrvState(driverName.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamSetupStill(param: MutPtr): Int =
    libcPspSceUsbCamSetupStill(param.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamSetupStillEx(param: MutPtr): Int =
    libcPspSceUsbCamSetupStillEx(param.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamStillInputBlocking(buf: MutPtr, size: Usize): Int =
    libcPspSceUsbCamStillInputBlocking(buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceUsbCamStillInput(buf: MutPtr, size: Usize): Int =
    libcPspSceUsbCamStillInput(buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceUsbCamStillWaitInputEnd(): Int =
    libcPspSceUsbCamStillWaitInputEnd()

public actual fun sceUsbCamStillPollInputEnd(): Int =
    libcPspSceUsbCamStillPollInputEnd()

public actual fun sceUsbCamStillCancelInput(): Int =
    libcPspSceUsbCamStillCancelInput()

public actual fun sceUsbCamStillGetInputLength(): Int =
    libcPspSceUsbCamStillGetInputLength()

public actual fun sceUsbCamSetupVideo(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    libcPspSceUsbCamSetupVideo(param.rawAddress.toCPointer<ByteVar>(), workArea.rawAddress.toCPointer<ByteVar>(), workAreaSize)

public actual fun sceUsbCamSetupVideoEx(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    libcPspSceUsbCamSetupVideoEx(param.rawAddress.toCPointer<ByteVar>(), workArea.rawAddress.toCPointer<ByteVar>(), workAreaSize)

public actual fun sceUsbCamStartVideo(): Int =
    libcPspSceUsbCamStartVideo()

public actual fun sceUsbCamStopVideo(): Int =
    libcPspSceUsbCamStopVideo()

public actual fun sceUsbCamReadVideoFrameBlocking(buf: MutPtr, size: Usize): Int =
    libcPspSceUsbCamReadVideoFrameBlocking(buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceUsbCamReadVideoFrame(buf: MutPtr, size: Usize): Int =
    libcPspSceUsbCamReadVideoFrame(buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceUsbCamWaitReadVideoFrameEnd(): Int =
    libcPspSceUsbCamWaitReadVideoFrameEnd()

public actual fun sceUsbCamPollReadVideoFrameEnd(): Int =
    libcPspSceUsbCamPollReadVideoFrameEnd()

public actual fun sceUsbCamGetReadVideoFrameSize(): Int =
    libcPspSceUsbCamGetReadVideoFrameSize()

public actual fun sceUsbCamSetSaturation(saturation: Int): Int =
    libcPspSceUsbCamSetSaturation(saturation)

public actual fun sceUsbCamSetBrightness(brightness: Int): Int =
    libcPspSceUsbCamSetBrightness(brightness)

public actual fun sceUsbCamSetContrast(contrast: Int): Int =
    libcPspSceUsbCamSetContrast(contrast)

public actual fun sceUsbCamSetSharpness(sharpness: Int): Int =
    libcPspSceUsbCamSetSharpness(sharpness)

public actual fun sceUsbCamSetImageEffectMode(effectMode: UsbCamEffectMode): Int =
    libcPspSceUsbCamSetImageEffectMode(effectMode.toInt())

public actual fun sceUsbCamSetEvLevel(exposureLevel: UsbCamEvLevel): Int =
    libcPspSceUsbCamSetEvLevel(exposureLevel.toInt())

public actual fun sceUsbCamSetReverseMode(reverseFlags: Int): Int =
    libcPspSceUsbCamSetReverseMode(reverseFlags)

public actual fun sceUsbCamSetZoom(zoom: Int): Int =
    libcPspSceUsbCamSetZoom(zoom)

public actual fun sceUsbCamGetSaturation(saturation: MutPtr): Int =
    libcPspSceUsbCamGetSaturation(saturation.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetBrightness(brightness: MutPtr): Int =
    libcPspSceUsbCamGetBrightness(brightness.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetContrast(contrast: MutPtr): Int =
    libcPspSceUsbCamGetContrast(contrast.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetSharpness(sharpness: MutPtr): Int =
    libcPspSceUsbCamGetSharpness(sharpness.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetImageEffectMode(effectMode: MutPtr): Int =
    libcPspSceUsbCamGetImageEffectMode(effectMode.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetEvLevel(exposureLevel: MutPtr): Int =
    libcPspSceUsbCamGetEvLevel(exposureLevel.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetReverseMode(reverseFlags: MutPtr): Int =
    libcPspSceUsbCamGetReverseMode(reverseFlags.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamGetZoom(zoom: MutPtr): Int =
    libcPspSceUsbCamGetZoom(zoom.rawAddress.toCPointer<ByteVar>())

public actual fun sceUsbCamAutoImageReverseSW(on: Int): Int =
    libcPspSceUsbCamAutoImageReverseSW(on)

public actual fun sceUsbCamGetAutoImageReverseState(): Int =
    libcPspSceUsbCamGetAutoImageReverseState()

public actual fun sceUsbCamGetLensDirection(): Int =
    libcPspSceUsbCamGetLensDirection()

public actual fun sceUsbstorBootRegisterNotify(eventFlag: SceUid): Int =
    libcPspSceUsbstorBootRegisterNotify(eventFlag.value)

public actual fun sceUsbstorBootUnregisterNotify(eventFlag: UInt): Int =
    libcPspSceUsbstorBootUnregisterNotify(eventFlag)

public actual fun sceUsbstorBootSetCapacity(size: UInt): Int =
    libcPspSceUsbstorBootSetCapacity(size)

public actual fun scePowerRegisterCallback(slot: Int, cbid: SceUid): Int =
    libcPspScePowerRegisterCallback(slot, cbid.value)

public actual fun scePowerUnregisterCallback(slot: Int): Int =
    libcPspScePowerUnregisterCallback(slot)

public actual fun scePowerIsPowerOnline(): Int =
    libcPspScePowerIsPowerOnline()

public actual fun scePowerIsBatteryExist(): Int =
    libcPspScePowerIsBatteryExist()

public actual fun scePowerIsBatteryCharging(): Int =
    libcPspScePowerIsBatteryCharging()

public actual fun scePowerGetBatteryChargingStatus(): Int =
    libcPspScePowerGetBatteryChargingStatus()

public actual fun scePowerIsLowBattery(): Int =
    libcPspScePowerIsLowBattery()

public actual fun scePowerGetBatteryLifePercent(): Int =
    libcPspScePowerGetBatteryLifePercent()

public actual fun scePowerGetBatteryLifeTime(): Int =
    libcPspScePowerGetBatteryLifeTime()

public actual fun scePowerGetBatteryTemp(): Int =
    libcPspScePowerGetBatteryTemp()

public actual fun scePowerGetBatteryElec(): Int =
    libcPspScePowerGetBatteryElec()

public actual fun scePowerGetBatteryVolt(): Int =
    libcPspScePowerGetBatteryVolt()

public actual fun scePowerSetCpuClockFrequency(cpufreq: Int): Int =
    libcPspScePowerSetCpuClockFrequency(cpufreq)

public actual fun scePowerSetBusClockFrequency(busfreq: Int): Int =
    libcPspScePowerSetBusClockFrequency(busfreq)

public actual fun scePowerGetCpuClockFrequency(): Int =
    libcPspScePowerGetCpuClockFrequency()

public actual fun scePowerGetCpuClockFrequencyInt(): Int =
    libcPspScePowerGetCpuClockFrequencyInt()

public actual fun scePowerGetCpuClockFrequencyFloat(): Float =
    libcPspScePowerGetCpuClockFrequencyFloat()

public actual fun scePowerGetBusClockFrequency(): Int =
    libcPspScePowerGetBusClockFrequency()

public actual fun scePowerGetBusClockFrequencyInt(): Int =
    libcPspScePowerGetBusClockFrequencyInt()

public actual fun scePowerGetBusClockFrequencyFloat(): Float =
    libcPspScePowerGetBusClockFrequencyFloat()

public actual fun scePowerSetClockFrequency(pllfreq: Int, cpufreq: Int, busfreq: Int): Int =
    libcPspScePowerSetClockFrequency(pllfreq, cpufreq, busfreq)

public actual fun scePowerLock(unknown: Int): Int =
    libcPspScePowerLock(unknown)

public actual fun scePowerUnlock(unknown: Int): Int =
    libcPspScePowerUnlock(unknown)

public actual fun scePowerTick(t: PowerTick): Int =
    libcPspScePowerTick(t.toUInt())

public actual fun scePowerGetIdleTimer(): Int =
    libcPspScePowerGetIdleTimer()

public actual fun scePowerIdleTimerEnable(unknown: Int): Int =
    libcPspScePowerIdleTimerEnable(unknown)

public actual fun scePowerIdleTimerDisable(unknown: Int): Int =
    libcPspScePowerIdleTimerDisable(unknown)

public actual fun scePowerRequestStandby(): Int =
    libcPspScePowerRequestStandby()

public actual fun scePowerRequestSuspend(): Int =
    libcPspScePowerRequestSuspend()

public actual fun sceWlanDevIsPowerOn(): Int =
    libcPspSceWlanDevIsPowerOn()

public actual fun sceWlanGetSwitchState(): Int =
    libcPspSceWlanGetSwitchState()

public actual fun sceWlanGetEtherAddr(etherAddr: MutPtr): Int =
    libcPspSceWlanGetEtherAddr(etherAddr.rawAddress.toCPointer<ByteVar>())

public actual fun sceWlanDevAttach(): Int =
    libcPspSceWlanDevAttach()

public actual fun sceWlanDevDetach(): Int =
    libcPspSceWlanDevDetach()

public actual fun sceRtcGetTickResolution(): UInt =
    libcPspSceRtcGetTickResolution()

public actual fun sceRtcGetCurrentTick(tick: MutPtr): Int =
    libcPspSceRtcGetCurrentTick(tick.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcGetCurrentClock(tm: MutPtr, tz: Int): Int =
    libcPspSceRtcGetCurrentClock(tm.rawAddress.toCPointer<ByteVar>(), tz)

public actual fun sceRtcGetCurrentClockLocalTime(tm: MutPtr): Int =
    libcPspSceRtcGetCurrentClockLocalTime(tm.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcConvertUtcToLocalTime(tickUtc: ConstPtr, tickLocal: MutPtr): Int =
    libcPspSceRtcConvertUtcToLocalTime(tickUtc.rawAddress.toCPointer<ByteVar>(), tickLocal.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcConvertLocalTimeToUTC(tickLocal: ConstPtr, tickUtc: MutPtr): Int =
    libcPspSceRtcConvertLocalTimeToUTC(tickLocal.rawAddress.toCPointer<ByteVar>(), tickUtc.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcIsLeapYear(year: Int): Int =
    libcPspSceRtcIsLeapYear(year)

public actual fun sceRtcGetDaysInMonth(year: Int, month: Int): Int =
    libcPspSceRtcGetDaysInMonth(year, month)

public actual fun sceRtcGetDayOfWeek(year: Int, month: Int, day: Int): Int =
    libcPspSceRtcGetDayOfWeek(year, month, day)

public actual fun sceRtcCheckValid(date: ConstPtr): Int =
    libcPspSceRtcCheckValid(date.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcSetTick(date: MutPtr, tick: ConstPtr): Int =
    libcPspSceRtcSetTick(date.rawAddress.toCPointer<ByteVar>(), tick.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcGetTick(date: ConstPtr, tick: MutPtr): Int =
    libcPspSceRtcGetTick(date.rawAddress.toCPointer<ByteVar>(), tick.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcCompareTick(tick1: ConstPtr, tick2: ConstPtr): Int =
    libcPspSceRtcCompareTick(tick1.rawAddress.toCPointer<ByteVar>(), tick2.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcTickAddTicks(destTick: MutPtr, srcTick: ConstPtr, numTicks: ULong): Int =
    libcPspSceRtcTickAddTicks(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numTicks)

public actual fun sceRtcTickAddMicroseconds(destTick: MutPtr, srcTick: ConstPtr, numMs: ULong): Int =
    libcPspSceRtcTickAddMicroseconds(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numMs)

public actual fun sceRtcTickAddSeconds(destTick: MutPtr, srcTick: ConstPtr, numSeconds: ULong): Int =
    libcPspSceRtcTickAddSeconds(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numSeconds)

public actual fun sceRtcTickAddMinutes(destTick: MutPtr, srcTick: ConstPtr, numMinutes: ULong): Int =
    libcPspSceRtcTickAddMinutes(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numMinutes)

public actual fun sceRtcTickAddHours(destTick: MutPtr, srcTick: ConstPtr, numHours: ULong): Int =
    libcPspSceRtcTickAddHours(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numHours)

public actual fun sceRtcTickAddDays(destTick: MutPtr, srcTick: ConstPtr, numDays: ULong): Int =
    libcPspSceRtcTickAddDays(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numDays)

public actual fun sceRtcTickAddWeeks(destTick: MutPtr, srcTick: ConstPtr, numWeeks: ULong): Int =
    libcPspSceRtcTickAddWeeks(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numWeeks)

public actual fun sceRtcTickAddMonths(destTick: MutPtr, srcTick: ConstPtr, numMonths: ULong): Int =
    libcPspSceRtcTickAddMonths(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numMonths)

public actual fun sceRtcTickAddYears(destTick: MutPtr, srcTick: ConstPtr, numYears: ULong): Int =
    libcPspSceRtcTickAddYears(destTick.rawAddress.toCPointer<ByteVar>(), srcTick.rawAddress.toCPointer<ByteVar>(), numYears)

public actual fun sceRtcSetTimeT(date: MutPtr, time: UInt): Int =
    libcPspSceRtcSetTimeT(date.rawAddress.toCPointer<ByteVar>(), time)

public actual fun sceRtcGetTimeT(date: ConstPtr, time: MutPtr): Int =
    libcPspSceRtcGetTimeT(date.rawAddress.toCPointer<ByteVar>(), time.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcSetTime64T(date: MutPtr, time: ULong): Int =
    libcPspSceRtcSetTime64T(date.rawAddress.toCPointer<ByteVar>(), time)

public actual fun sceRtcGetTime64T(date: ConstPtr, time: MutPtr): Int =
    libcPspSceRtcGetTime64T(date.rawAddress.toCPointer<ByteVar>(), time.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcSetDosTime(date: MutPtr, dosTime: UInt): Int =
    libcPspSceRtcSetDosTime(date.rawAddress.toCPointer<ByteVar>(), dosTime)

public actual fun sceRtcGetDosTime(date: MutPtr, dosTime: UInt): Int =
    libcPspSceRtcGetDosTime(date.rawAddress.toCPointer<ByteVar>(), dosTime)

public actual fun sceRtcSetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    libcPspSceRtcSetWin32FileTime(date.rawAddress.toCPointer<ByteVar>(), time.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcGetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    libcPspSceRtcGetWin32FileTime(date.rawAddress.toCPointer<ByteVar>(), time.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcParseDateTime(destTick: MutPtr, dateString: ConstPtr): Int =
    libcPspSceRtcParseDateTime(destTick.rawAddress.toCPointer<ByteVar>(), dateString.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcFormatRFC3339(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    libcPspSceRtcFormatRFC3339(pszDateTime.rawAddress.toCPointer<ByteVar>(), pUtc.rawAddress.toCPointer<ByteVar>(), timeZoneMinutes)

public actual fun sceRtcFormatRFC3339LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    libcPspSceRtcFormatRFC3339LocalTime(pszDateTime.rawAddress.toCPointer<ByteVar>(), pUtc.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcParseRFC3339(pUtc: MutPtr, pszDateTime: ConstPtr): Int =
    libcPspSceRtcParseRFC3339(pUtc.rawAddress.toCPointer<ByteVar>(), pszDateTime.rawAddress.toCPointer<ByteVar>())

public actual fun sceRtcFormatRFC2822(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    libcPspSceRtcFormatRFC2822(pszDateTime.rawAddress.toCPointer<ByteVar>(), pUtc.rawAddress.toCPointer<ByteVar>(), timeZoneMinutes)

public actual fun sceRtcFormatRFC2822LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    libcPspSceRtcFormatRFC2822LocalTime(pszDateTime.rawAddress.toCPointer<ByteVar>(), pUtc.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoOpen(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(libcPspSceIoOpen(file.rawAddress.toCPointer<ByteVar>(), flags, permissions))

public actual fun sceIoOpenAsync(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(libcPspSceIoOpenAsync(file.rawAddress.toCPointer<ByteVar>(), flags, permissions))

public actual fun sceIoClose(fd: SceUid): Int =
    libcPspSceIoClose(fd.value)

public actual fun sceIoCloseAsync(fd: SceUid): Int =
    libcPspSceIoCloseAsync(fd.value)

public actual fun sceIoRead(fd: SceUid, data: MutPtr, size: UInt): Int =
    libcPspSceIoRead(fd.value, data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceIoReadAsync(fd: SceUid, data: MutPtr, size: UInt): Int =
    libcPspSceIoReadAsync(fd.value, data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceIoWrite(fd: SceUid, data: ConstPtr, size: Usize): Int =
    libcPspSceIoWrite(fd.value, data.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceIoWriteAsync(fd: SceUid, data: ConstPtr, size: UInt): Int =
    libcPspSceIoWriteAsync(fd.value, data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceIoLseek(fd: SceUid, offset: Long, whence: IoWhence): Long =
    libcPspSceIoLseek(fd.value, offset, whence.toUInt())

public actual fun sceIoLseekAsync(fd: SceUid, offset: Long, whence: IoWhence): Int =
    libcPspSceIoLseekAsync(fd.value, offset, whence.toUInt())

public actual fun sceIoLseek32(fd: SceUid, offset: Int, whence: IoWhence): Int =
    libcPspSceIoLseek32(fd.value, offset, whence.toUInt())

public actual fun sceIoLseek32Async(fd: SceUid, offset: Int, whence: IoWhence): Int =
    libcPspSceIoLseek32Async(fd.value, offset, whence.toUInt())

public actual fun sceIoRemove(file: ConstPtr): Int =
    libcPspSceIoRemove(file.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoMkdir(dir: ConstPtr, mode: IoPermissions): Int =
    libcPspSceIoMkdir(dir.rawAddress.toCPointer<ByteVar>(), mode)

public actual fun sceIoRmdir(path: ConstPtr): Int =
    libcPspSceIoRmdir(path.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoChdir(path: ConstPtr): Int =
    libcPspSceIoChdir(path.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoRename(oldname: ConstPtr, newname: ConstPtr): Int =
    libcPspSceIoRename(oldname.rawAddress.toCPointer<ByteVar>(), newname.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoDopen(dirname: ConstPtr): SceUid =
    SceUid(libcPspSceIoDopen(dirname.rawAddress.toCPointer<ByteVar>()))

public actual fun sceIoDread(fd: SceUid, dir: MutPtr): Int =
    libcPspSceIoDread(fd.value, dir.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoDclose(fd: SceUid): Int =
    libcPspSceIoDclose(fd.value)

public actual fun sceIoDevctl(dev: ConstPtr, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    libcPspSceIoDevctl(dev.rawAddress.toCPointer<ByteVar>(), cmd, indata.rawAddress.toCPointer<ByteVar>(), inlen, outdata.rawAddress.toCPointer<ByteVar>(), outlen)

public actual fun sceIoAssign(dev1: ConstPtr, dev2: ConstPtr, dev3: ConstPtr, mode: IoAssignPerms, unk1: MutPtr, unk2: Int): Int =
    libcPspSceIoAssign(dev1.rawAddress.toCPointer<ByteVar>(), dev2.rawAddress.toCPointer<ByteVar>(), dev3.rawAddress.toCPointer<ByteVar>(), mode.toUInt(), unk1.rawAddress.toCPointer<ByteVar>(), unk2)

public actual fun sceIoUnassign(dev: ConstPtr): Int =
    libcPspSceIoUnassign(dev.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoGetstat(file: ConstPtr, stat: MutPtr): Int =
    libcPspSceIoGetstat(file.rawAddress.toCPointer<ByteVar>(), stat.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoChstat(file: ConstPtr, stat: MutPtr, bits: Int): Int =
    libcPspSceIoChstat(file.rawAddress.toCPointer<ByteVar>(), stat.rawAddress.toCPointer<ByteVar>(), bits)

public actual fun sceIoIoctl(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    libcPspSceIoIoctl(fd.value, cmd, indata.rawAddress.toCPointer<ByteVar>(), inlen, outdata.rawAddress.toCPointer<ByteVar>(), outlen)

public actual fun sceIoIoctlAsync(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    libcPspSceIoIoctlAsync(fd.value, cmd, indata.rawAddress.toCPointer<ByteVar>(), inlen, outdata.rawAddress.toCPointer<ByteVar>(), outlen)

public actual fun sceIoSync(device: ConstPtr, unk: UInt): Int =
    libcPspSceIoSync(device.rawAddress.toCPointer<ByteVar>(), unk)

public actual fun sceIoWaitAsync(fd: SceUid, res: MutPtr): Int =
    libcPspSceIoWaitAsync(fd.value, res.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoWaitAsyncCB(fd: SceUid, res: MutPtr): Int =
    libcPspSceIoWaitAsyncCB(fd.value, res.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoPollAsync(fd: SceUid, res: MutPtr): Int =
    libcPspSceIoPollAsync(fd.value, res.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoGetAsyncStat(fd: SceUid, poll: Int, res: MutPtr): Int =
    libcPspSceIoGetAsyncStat(fd.value, poll, res.rawAddress.toCPointer<ByteVar>())

public actual fun sceIoCancel(fd: SceUid): Int =
    libcPspSceIoCancel(fd.value)

public actual fun sceIoGetDevType(fd: SceUid): Int =
    libcPspSceIoGetDevType(fd.value)

public actual fun sceIoChangeAsyncPriority(fd: SceUid, pri: Int): Int =
    libcPspSceIoChangeAsyncPriority(fd.value, pri)

public actual fun sceIoSetAsyncCallback(fd: SceUid, cb: SceUid, argp: MutPtr): Int =
    libcPspSceIoSetAsyncCallback(fd.value, cb.value, argp.rawAddress.toCPointer<ByteVar>())

public actual fun sceJpegInitMJpeg(): Int =
    libcPspSceJpegInitMJpeg()

public actual fun sceJpegFinishMJpeg(): Int =
    libcPspSceJpegFinishMJpeg()

public actual fun sceJpegCreateMJpeg(width: Int, height: Int): Int =
    libcPspSceJpegCreateMJpeg(width, height)

public actual fun sceJpegDeleteMJpeg(): Int =
    libcPspSceJpegDeleteMJpeg()

public actual fun sceJpegDecodeMJpeg(jpegBuf: MutPtr, size: Usize, rgba: MutPtr, unk: UInt): Int =
    libcPspSceJpegDecodeMJpeg(jpegBuf.rawAddress.toCPointer<ByteVar>(), size.toULong(), rgba.rawAddress.toCPointer<ByteVar>(), unk)

public actual fun sceUmdCheckMedium(): Int =
    libcPspSceUmdCheckMedium()

public actual fun sceUmdGetDiscInfo(info: MutPtr): Int =
    libcPspSceUmdGetDiscInfo(info.rawAddress.toCPointer<ByteVar>())

public actual fun sceUmdActivate(unit: Int, drive: ConstPtr): Int =
    libcPspSceUmdActivate(unit, drive.rawAddress.toCPointer<ByteVar>())

public actual fun sceUmdDeactivate(unit: Int, drive: ConstPtr): Int =
    libcPspSceUmdDeactivate(unit, drive.rawAddress.toCPointer<ByteVar>())

public actual fun sceUmdWaitDriveStat(state: Int): Int =
    libcPspSceUmdWaitDriveStat(state)

public actual fun sceUmdWaitDriveStatWithTimer(state: Int, timeout: UInt): Int =
    libcPspSceUmdWaitDriveStatWithTimer(state, timeout)

public actual fun sceUmdWaitDriveStatCB(state: Int, timeout: UInt): Int =
    libcPspSceUmdWaitDriveStatCB(state, timeout)

public actual fun sceUmdCancelWaitDriveStat(): Int =
    libcPspSceUmdCancelWaitDriveStat()

public actual fun sceUmdGetDriveStat(): Int =
    libcPspSceUmdGetDriveStat()

public actual fun sceUmdGetErrorStat(): Int =
    libcPspSceUmdGetErrorStat()

public actual fun sceUmdRegisterUMDCallBack(cbid: Int): Int =
    libcPspSceUmdRegisterUMDCallBack(cbid)

public actual fun sceUmdUnRegisterUMDCallBack(cbid: Int): Int =
    libcPspSceUmdUnRegisterUMDCallBack(cbid)

public actual fun sceUmdReplacePermit(): Int =
    libcPspSceUmdReplacePermit()

public actual fun sceUmdReplaceProhibit(): Int =
    libcPspSceUmdReplaceProhibit()

public actual fun sceMpegInit(): Int =
    libcPspSceMpegInit()

public actual fun sceMpegFinish() {
    libcPspSceMpegFinish()
}

public actual fun sceMpegRingbufferQueryMemSize(packets: Int): Int =
    libcPspSceMpegRingbufferQueryMemSize(packets)

public actual fun sceMpegRingbufferConstruct(ringbuffer: MutPtr, packets: Int, data: MutPtr, size: Int, callback: CFnPtr?, cbParam: MutPtr): Int =
    libcPspSceMpegRingbufferConstruct(ringbuffer.rawAddress.toCPointer<ByteVar>(), packets, data.rawAddress.toCPointer<ByteVar>(), size, (callback?.rawAddress ?: 0L).toCPointer<ByteVar>(), cbParam.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegRingbufferDestruct(ringbuffer: MutPtr) {
    libcPspSceMpegRingbufferDestruct(ringbuffer.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceMpegRingbufferAvailableSize(ringbuffer: MutPtr): Int =
    libcPspSceMpegRingbufferAvailableSize(ringbuffer.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegRingbufferPut(ringbuffer: MutPtr, numPackets: Int, available: Int): Int =
    libcPspSceMpegRingbufferPut(ringbuffer.rawAddress.toCPointer<ByteVar>(), numPackets, available)

public actual fun sceMpegQueryMemSize(unk: Int): Int =
    libcPspSceMpegQueryMemSize(unk)

public actual fun sceMpegCreate(handle: SceMpeg, data: MutPtr, size: Int, ringbuffer: MutPtr, frameWidth: Int, unk1: Int, unk2: Int): Int =
    libcPspSceMpegCreate(handle.value.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), size, ringbuffer.rawAddress.toCPointer<ByteVar>(), frameWidth, unk1, unk2)

public actual fun sceMpegDelete(handle: SceMpeg) {
    libcPspSceMpegDelete(handle.value.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceMpegQueryStreamOffset(handle: SceMpeg, buffer: MutPtr, offset: MutPtr): Int =
    libcPspSceMpegQueryStreamOffset(handle.value.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), offset.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegQueryStreamSize(buffer: MutPtr, size: MutPtr): Int =
    libcPspSceMpegQueryStreamSize(buffer.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegRegistStream(handle: SceMpeg, streamId: Int, unk: Int): SceMpegStream =
    SceMpegStream(MutPtr(libcPspSceMpegRegistStream(handle.value.rawAddress.toCPointer<ByteVar>(), streamId, unk)?.toLong() ?: 0L))

public actual fun sceMpegUnRegistStream(handle: SceMpeg, stream: SceMpegStream) {
    libcPspSceMpegUnRegistStream(handle.value.rawAddress.toCPointer<ByteVar>(), stream.value.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceMpegFlushAllStream(handle: SceMpeg): Int =
    libcPspSceMpegFlushAllStream(handle.value.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegMallocAvcEsBuf(handle: SceMpeg): MutPtr =
    MutPtr(libcPspSceMpegMallocAvcEsBuf(handle.value.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun sceMpegFreeAvcEsBuf(handle: SceMpeg, buf: MutPtr) {
    libcPspSceMpegFreeAvcEsBuf(handle.value.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceMpegQueryAtracEsSize(handle: SceMpeg, esSize: MutPtr, outSize: MutPtr): Int =
    libcPspSceMpegQueryAtracEsSize(handle.value.rawAddress.toCPointer<ByteVar>(), esSize.rawAddress.toCPointer<ByteVar>(), outSize.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegInitAu(handle: SceMpeg, esBuffer: MutPtr, au: MutPtr): Int =
    libcPspSceMpegInitAu(handle.value.rawAddress.toCPointer<ByteVar>(), esBuffer.rawAddress.toCPointer<ByteVar>(), au.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegGetAvcAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    libcPspSceMpegGetAvcAu(handle.value.rawAddress.toCPointer<ByteVar>(), stream.value.rawAddress.toCPointer<ByteVar>(), au.rawAddress.toCPointer<ByteVar>(), unk.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegAvcDecodeMode(handle: SceMpeg, mode: MutPtr): Int =
    libcPspSceMpegAvcDecodeMode(handle.value.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegAvcDecode(handle: SceMpeg, au: MutPtr, iframeWidth: Int, buffer: MutPtr, init: MutPtr): Int =
    libcPspSceMpegAvcDecode(handle.value.rawAddress.toCPointer<ByteVar>(), au.rawAddress.toCPointer<ByteVar>(), iframeWidth, buffer.rawAddress.toCPointer<ByteVar>(), init.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegAvcDecodeStop(handle: SceMpeg, frameWidth: Int, buffer: MutPtr, status: MutPtr): Int =
    libcPspSceMpegAvcDecodeStop(handle.value.rawAddress.toCPointer<ByteVar>(), frameWidth, buffer.rawAddress.toCPointer<ByteVar>(), status.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegGetAtracAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    libcPspSceMpegGetAtracAu(handle.value.rawAddress.toCPointer<ByteVar>(), stream.value.rawAddress.toCPointer<ByteVar>(), au.rawAddress.toCPointer<ByteVar>(), unk.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegAtracDecode(handle: SceMpeg, au: MutPtr, buffer: MutPtr, init: Int): Int =
    libcPspSceMpegAtracDecode(handle.value.rawAddress.toCPointer<ByteVar>(), au.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), init)

public actual fun sceMpegBaseYCrCbCopyVme(yuvBuffer: MutPtr, buffer: MutPtr, type: Int): Int =
    libcPspSceMpegBaseYCrCbCopyVme(yuvBuffer.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), type)

public actual fun sceMpegBaseCscInit(width: Int): Int =
    libcPspSceMpegBaseCscInit(width)

public actual fun sceMpegBaseCscVme(rgbBuffer: MutPtr, rgbBuffer2: MutPtr, width: Int, yCrCbBuffer: MutPtr): Int =
    libcPspSceMpegBaseCscVme(rgbBuffer.rawAddress.toCPointer<ByteVar>(), rgbBuffer2.rawAddress.toCPointer<ByteVar>(), width, yCrCbBuffer.rawAddress.toCPointer<ByteVar>())

public actual fun sceMpegbaseBea18f91(lli: MutPtr): Int =
    libcPspSceMpegbaseBea18f91(lli.rawAddress.toCPointer<ByteVar>())

public actual fun sceHprmPeekCurrentKey(key: MutPtr): Int =
    libcPspSceHprmPeekCurrentKey(key.rawAddress.toCPointer<ByteVar>())

public actual fun sceHprmPeekLatch(latch: MutPtr): Int =
    libcPspSceHprmPeekLatch(latch.rawAddress.toCPointer<ByteVar>())

public actual fun sceHprmReadLatch(latch: MutPtr): Int =
    libcPspSceHprmReadLatch(latch.rawAddress.toCPointer<ByteVar>())

public actual fun sceHprmIsHeadphoneExist(): Int =
    libcPspSceHprmIsHeadphoneExist()

public actual fun sceHprmIsRemoteExist(): Int =
    libcPspSceHprmIsRemoteExist()

public actual fun sceHprmIsMicrophoneExist(): Int =
    libcPspSceHprmIsMicrophoneExist()

public actual fun sceGuDepthBuffer(zbp: MutPtr, zbw: Int) {
    libcPspSceGuDepthBuffer(zbp.rawAddress.toCPointer<ByteVar>(), zbw)
}

public actual fun sceGuDispBuffer(width: Int, height: Int, dispbp: MutPtr, dispbw: Int) {
    libcPspSceGuDispBuffer(width, height, dispbp.rawAddress.toCPointer<ByteVar>(), dispbw)
}

public actual fun sceGuDrawBuffer(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    libcPspSceGuDrawBuffer(psm.toUInt(), fbp.rawAddress.toCPointer<ByteVar>(), fbw)
}

public actual fun sceGuDrawBufferList(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    libcPspSceGuDrawBufferList(psm.toUInt(), fbp.rawAddress.toCPointer<ByteVar>(), fbw)
}

public actual fun sceGuDisplay(state: Boolean): Boolean =
    libcPspSceGuDisplay(state)

public actual fun sceGuDepthFunc(function: DepthFunc) {
    libcPspSceGuDepthFunc(function.toUInt())
}

public actual fun sceGuDepthMask(mask: Int) {
    libcPspSceGuDepthMask(mask)
}

public actual fun sceGuDepthOffset(offset: Int) {
    libcPspSceGuDepthOffset(offset)
}

public actual fun sceGuDepthRange(near: Int, far: Int) {
    libcPspSceGuDepthRange(near, far)
}

public actual fun sceGuFog(near: Float, far: Float, color: UInt) {
    libcPspSceGuFog(near, far, color)
}

public actual fun sceGuInit() {
    libcPspSceGuInit()
}

public actual fun sceGuTerm() {
    libcPspSceGuTerm()
}

public actual fun sceGuBreak(mode: Int) {
    libcPspSceGuBreak(mode)
}

public actual fun sceGuContinue() {
    libcPspSceGuContinue()
}

public actual fun sceGuSetCallback(signal: GuCallbackId, callback: CFnPtr?): CFnPtr? =
    (libcPspSceGuSetCallback(signal.toUInt(), (callback?.rawAddress ?: 0L).toCPointer<ByteVar>())?.toLong() ?: 0L).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

public actual fun sceGuSignal(behavior: SignalBehavior, signal: Int) {
    libcPspSceGuSignal(behavior.toUInt(), signal)
}

public actual fun sceGuSendCommandf(cmd: GeCommand, argument: Float) {
    libcPspSceGuSendCommandf(cmd.toUByte(), argument)
}

public actual fun sceGuSendCommandi(cmd: GeCommand, argument: Int) {
    libcPspSceGuSendCommandi(cmd.toUByte(), argument)
}

public actual fun sceGuGetMemory(size: Int): MutPtr =
    MutPtr(libcPspSceGuGetMemory(size)?.toLong() ?: 0L)

public actual fun sceGuStart(contextType: GuContextType, list: MutPtr) {
    libcPspSceGuStart(contextType.toUInt(), list.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuFinish(): Int =
    libcPspSceGuFinish()

public actual fun sceGuFinishId(id: UInt): Int =
    libcPspSceGuFinishId(id)

public actual fun sceGuCallList(list: ConstPtr) {
    libcPspSceGuCallList(list.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuCallMode(mode: Int) {
    libcPspSceGuCallMode(mode)
}

public actual fun sceGuCheckList(): Int =
    libcPspSceGuCheckList()

public actual fun sceGuSendList(mode: GuQueueMode, list: ConstPtr, context: MutPtr) {
    libcPspSceGuSendList(mode.toUInt(), list.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuSwapBuffers(): MutPtr =
    MutPtr(libcPspSceGuSwapBuffers()?.toLong() ?: 0L)

public actual fun sceGuSync(mode: GuSyncMode, behavior: GuSyncBehavior): GeListState =
    GeListState.fromValue(libcPspSceGuSync(mode.toUInt(), behavior.toUInt()))

public actual fun sceGuDrawArray(prim: GuPrimitive, vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGuDrawArray(prim.toUInt(), vtype, count, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuBeginObject(vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGuBeginObject(vtype, count, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuEndObject() {
    libcPspSceGuEndObject()
}

public actual fun sceGuSetStatus(state: GuState, status: Int) {
    libcPspSceGuSetStatus(state.toUInt(), status)
}

public actual fun sceGuGetStatus(state: GuState): Boolean =
    libcPspSceGuGetStatus(state.toUInt())

public actual fun sceGuSetAllStatus(status: Int) {
    libcPspSceGuSetAllStatus(status)
}

public actual fun sceGuGetAllStatus(): Int =
    libcPspSceGuGetAllStatus()

public actual fun sceGuEnable(state: GuState) {
    libcPspSceGuEnable(state.toUInt())
}

public actual fun sceGuDisable(state: GuState) {
    libcPspSceGuDisable(state.toUInt())
}

public actual fun sceGuLight(light: Int, type: LightType, components: Int, position: ScePspFVector3) {
    val positionLayout = ScePspFVector3.TYPE_LAYOUT
    val positionSize = maxOf(1L, positionLayout.sizeBytes)
    val positionAlign = maxOf(1L, positionLayout.alignBytes)
    var positionAddr = 0L
    try {
        positionAddr = kmAlloc(positionSize, positionAlign)
        positionLayout.writeNative(positionAddr, position)
        libcPspSceGuLight(light, type.toUInt(), components, positionAddr.toCPointer<ByteVar>())
    } finally {
        if (positionAddr != 0L) kmDealloc(positionAddr, positionSize, positionAlign)
    }
}

public actual fun sceGuLightAtt(light: Int, atten0: Float, atten1: Float, atten2: Float) {
    libcPspSceGuLightAtt(light, atten0, atten1, atten2)
}

public actual fun sceGuLightColor(light: Int, component: Int, color: UInt) {
    libcPspSceGuLightColor(light, component, color)
}

public actual fun sceGuLightMode(mode: LightMode) {
    libcPspSceGuLightMode(mode.toUInt())
}

public actual fun sceGuLightSpot(light: Int, direction: ScePspFVector3, exponent: Float, cutoff: Float) {
    val directionLayout = ScePspFVector3.TYPE_LAYOUT
    val directionSize = maxOf(1L, directionLayout.sizeBytes)
    val directionAlign = maxOf(1L, directionLayout.alignBytes)
    var directionAddr = 0L
    try {
        directionAddr = kmAlloc(directionSize, directionAlign)
        directionLayout.writeNative(directionAddr, direction)
        libcPspSceGuLightSpot(light, directionAddr.toCPointer<ByteVar>(), exponent, cutoff)
    } finally {
        if (directionAddr != 0L) kmDealloc(directionAddr, directionSize, directionAlign)
    }
}

public actual fun sceGuClear(flags: Int) {
    libcPspSceGuClear(flags)
}

public actual fun sceGuClearColor(color: UInt) {
    libcPspSceGuClearColor(color)
}

public actual fun sceGuClearDepth(depth: UInt) {
    libcPspSceGuClearDepth(depth)
}

public actual fun sceGuClearStencil(stencil: UInt) {
    libcPspSceGuClearStencil(stencil)
}

public actual fun sceGuPixelMask(mask: UInt) {
    libcPspSceGuPixelMask(mask)
}

public actual fun sceGuColor(color: UInt) {
    libcPspSceGuColor(color)
}

public actual fun sceGuColorFunc(func: ColorFunc, color: UInt, mask: UInt) {
    libcPspSceGuColorFunc(func.toUInt(), color, mask)
}

public actual fun sceGuColorMaterial(components: Int) {
    libcPspSceGuColorMaterial(components)
}

public actual fun sceGuAlphaFunc(func: AlphaFunc, value: Int, mask: Int) {
    libcPspSceGuAlphaFunc(func.toUInt(), value, mask)
}

public actual fun sceGuAmbient(color: UInt) {
    libcPspSceGuAmbient(color)
}

public actual fun sceGuAmbientColor(color: UInt) {
    libcPspSceGuAmbientColor(color)
}

public actual fun sceGuBlendFunc(op: BlendOp, src: BlendSrc, dest: BlendDst, srcFix: UInt, destFix: UInt) {
    libcPspSceGuBlendFunc(op.toUInt(), src.toUInt(), dest.toUInt(), srcFix, destFix)
}

public actual fun sceGuMaterial(components: Int, color: UInt) {
    libcPspSceGuMaterial(components, color)
}

public actual fun sceGuModelColor(emissive: UInt, ambient: UInt, diffuse: UInt, specular: UInt) {
    libcPspSceGuModelColor(emissive, ambient, diffuse, specular)
}

public actual fun sceGuStencilFunc(func: StencilFunc, ref: Int, mask: Int) {
    libcPspSceGuStencilFunc(func.toUInt(), ref, mask)
}

public actual fun sceGuStencilOp(fail: StencilOperation, zfail: StencilOperation, zpass: StencilOperation) {
    libcPspSceGuStencilOp(fail.toUInt(), zfail.toUInt(), zpass.toUInt())
}

public actual fun sceGuSpecular(power: Float) {
    libcPspSceGuSpecular(power)
}

public actual fun sceGuFrontFace(order: FrontFaceDirection) {
    libcPspSceGuFrontFace(order.toUInt())
}

public actual fun sceGuLogicalOp(op: LogicalOperation) {
    libcPspSceGuLogicalOp(op.toUInt())
}

public actual fun sceGuSetDither(matrix: ScePspIMatrix4) {
    val matrixLayout = ScePspIMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        libcPspSceGuSetDither(matrixAddr.toCPointer<ByteVar>())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuShadeModel(mode: ShadingModel) {
    libcPspSceGuShadeModel(mode.toUInt())
}

public actual fun sceGuCopyImage(psm: DisplayPixelFormat, sx: Int, sy: Int, width: Int, height: Int, srcw: Int, src: MutPtr, dx: Int, dy: Int, destw: Int, dest: MutPtr) {
    libcPspSceGuCopyImage(psm.toUInt(), sx, sy, width, height, srcw, src.rawAddress.toCPointer<ByteVar>(), dx, dy, destw, dest.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuTexEnvColor(color: UInt) {
    libcPspSceGuTexEnvColor(color)
}

public actual fun sceGuTexFilter(min: TextureFilter, mag: TextureFilter) {
    libcPspSceGuTexFilter(min.toUInt(), mag.toUInt())
}

public actual fun sceGuTexFlush() {
    libcPspSceGuTexFlush()
}

public actual fun sceGuTexFunc(tfx: TextureEffect, tcc: TextureColorComponent) {
    libcPspSceGuTexFunc(tfx.toUInt(), tcc.toUInt())
}

public actual fun sceGuTexImage(mipmap: MipmapLevel, width: Int, height: Int, tbw: Int, tbp: ConstPtr) {
    libcPspSceGuTexImage(mipmap.toUInt(), width, height, tbw, tbp.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuTexLevelMode(mode: TextureLevelMode, bias: Float) {
    libcPspSceGuTexLevelMode(mode.toUInt(), bias)
}

public actual fun sceGuTexMapMode(mode: TextureMapMode, a1: UInt, a2: UInt) {
    libcPspSceGuTexMapMode(mode.toUInt(), a1, a2)
}

public actual fun sceGuTexMode(tpsm: TexturePixelFormat, maxmips: Int, a2: Int, swizzle: Int) {
    libcPspSceGuTexMode(tpsm.toUInt(), maxmips, a2, swizzle)
}

public actual fun sceGuTexOffset(u: Float, v: Float) {
    libcPspSceGuTexOffset(u, v)
}

public actual fun sceGuTexProjMapMode(mode: TextureProjectionMapMode) {
    libcPspSceGuTexProjMapMode(mode.toUInt())
}

public actual fun sceGuTexScale(u: Float, v: Float) {
    libcPspSceGuTexScale(u, v)
}

public actual fun sceGuTexSlope(slope: Float) {
    libcPspSceGuTexSlope(slope)
}

public actual fun sceGuTexSync() {
    libcPspSceGuTexSync()
}

public actual fun sceGuTexWrap(u: GuTexWrapMode, v: GuTexWrapMode) {
    libcPspSceGuTexWrap(u.toUInt(), v.toUInt())
}

public actual fun sceGuClutLoad(numBlocks: Int, cbp: ConstPtr) {
    libcPspSceGuClutLoad(numBlocks, cbp.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuClutMode(cpsm: ClutPixelFormat, shift: UInt, mask: UInt, a3: UInt) {
    libcPspSceGuClutMode(cpsm.toUInt(), shift, mask, a3)
}

public actual fun sceGuOffset(x: UInt, y: UInt) {
    libcPspSceGuOffset(x, y)
}

public actual fun sceGuScissor(x: Int, y: Int, w: Int, h: Int) {
    libcPspSceGuScissor(x, y, w, h)
}

public actual fun sceGuViewport(cx: Int, cy: Int, width: Int, height: Int) {
    libcPspSceGuViewport(cx, cy, width, height)
}

public actual fun sceGuDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGuDrawBezier(vType, uCount, vCount, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuPatchDivide(ulevel: UInt, vlevel: UInt) {
    libcPspSceGuPatchDivide(ulevel, vlevel)
}

public actual fun sceGuPatchFrontFace(a0: UInt) {
    libcPspSceGuPatchFrontFace(a0)
}

public actual fun sceGuPatchPrim(prim: PatchPrimitive) {
    libcPspSceGuPatchPrim(prim.toUInt())
}

public actual fun sceGuDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGuDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGuSetMatrix(type: MatrixMode, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        libcPspSceGuSetMatrix(type.toUInt(), matrixAddr.toCPointer<ByteVar>())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuBoneMatrix(index: UInt, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        libcPspSceGuBoneMatrix(index, matrixAddr.toCPointer<ByteVar>())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuMorphWeight(index: Int, weight: Float) {
    libcPspSceGuMorphWeight(index, weight)
}

public actual fun sceGuDrawArrayN(primitiveType: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGuDrawArrayN(primitiveType.toUInt(), vType, count, a3, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGumDrawArray(prim: GuPrimitive, vType: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGumDrawArray(prim.toUInt(), vType, count, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGumDrawArrayN(prim: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGumDrawArrayN(prim.toUInt(), vType, count, a3, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGumDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGumDrawBezier(vType, uCount, vCount, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGumDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    libcPspSceGumDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toCPointer<ByteVar>(), vertices.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceGumFastInverse() {
    libcPspSceGumFastInverse()
}

public actual fun sceGumFullInverse() {
    libcPspSceGumFullInverse()
}

public actual fun sceGumLoadIdentity() {
    libcPspSceGumLoadIdentity()
}

public actual fun sceGumLoadMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        libcPspSceGumLoadMatrix(mAddr.toCPointer<ByteVar>())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumLookAt(eye: ScePspFVector3, center: ScePspFVector3, up: ScePspFVector3) {
    val eyeLayout = ScePspFVector3.TYPE_LAYOUT
    val eyeSize = maxOf(1L, eyeLayout.sizeBytes)
    val eyeAlign = maxOf(1L, eyeLayout.alignBytes)
    var eyeAddr = 0L
    val centerLayout = ScePspFVector3.TYPE_LAYOUT
    val centerSize = maxOf(1L, centerLayout.sizeBytes)
    val centerAlign = maxOf(1L, centerLayout.alignBytes)
    var centerAddr = 0L
    val upLayout = ScePspFVector3.TYPE_LAYOUT
    val upSize = maxOf(1L, upLayout.sizeBytes)
    val upAlign = maxOf(1L, upLayout.alignBytes)
    var upAddr = 0L
    try {
        eyeAddr = kmAlloc(eyeSize, eyeAlign)
        eyeLayout.writeNative(eyeAddr, eye)
        centerAddr = kmAlloc(centerSize, centerAlign)
        centerLayout.writeNative(centerAddr, center)
        upAddr = kmAlloc(upSize, upAlign)
        upLayout.writeNative(upAddr, up)
        libcPspSceGumLookAt(eyeAddr.toCPointer<ByteVar>(), centerAddr.toCPointer<ByteVar>(), upAddr.toCPointer<ByteVar>())
    } finally {
        if (upAddr != 0L) kmDealloc(upAddr, upSize, upAlign)
        if (centerAddr != 0L) kmDealloc(centerAddr, centerSize, centerAlign)
        if (eyeAddr != 0L) kmDealloc(eyeAddr, eyeSize, eyeAlign)
    }
}

public actual fun sceGumMatrixMode(mode: MatrixMode) {
    libcPspSceGumMatrixMode(mode.toUInt())
}

public actual fun sceGumMultMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        libcPspSceGumMultMatrix(mAddr.toCPointer<ByteVar>())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumOrtho(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float) {
    libcPspSceGumOrtho(left, right, bottom, top, near, far)
}

public actual fun sceGumPerspective(fovy: Float, aspect: Float, near: Float, far: Float) {
    libcPspSceGumPerspective(fovy, aspect, near, far)
}

public actual fun sceGumPopMatrix() {
    libcPspSceGumPopMatrix()
}

public actual fun sceGumPushMatrix() {
    libcPspSceGumPushMatrix()
}

public actual fun sceGumRotateX(angle: Float) {
    libcPspSceGumRotateX(angle)
}

public actual fun sceGumRotateY(angle: Float) {
    libcPspSceGumRotateY(angle)
}

public actual fun sceGumRotateZ(angle: Float) {
    libcPspSceGumRotateZ(angle)
}

public actual fun sceGumRotateXYZ(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        libcPspSceGumRotateXYZ(vAddr.toCPointer<ByteVar>())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumRotateZYX(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        libcPspSceGumRotateZYX(vAddr.toCPointer<ByteVar>())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumScale(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        libcPspSceGumScale(vAddr.toCPointer<ByteVar>())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumStoreMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        libcPspSceGumStoreMatrix(mAddr.toCPointer<ByteVar>())
        val mAfter = mLayout.readNative(mAddr)
        m.x = mAfter.x
        m.y = mAfter.y
        m.z = mAfter.z
        m.w = mAfter.w
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumTranslate(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        libcPspSceGumTranslate(vAddr.toCPointer<ByteVar>())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumUpdateMatrix() {
    libcPspSceGumUpdateMatrix()
}

public actual fun sceMp3ReserveMp3Handle(args: MutPtr): Int =
    libcPspSceMp3ReserveMp3Handle(args.rawAddress.toCPointer<ByteVar>())

public actual fun sceMp3ReleaseMp3Handle(handle: Mp3Handle): Int =
    libcPspSceMp3ReleaseMp3Handle(handle.value)

public actual fun sceMp3InitResource(): Int =
    libcPspSceMp3InitResource()

public actual fun sceMp3TermResource(): Int =
    libcPspSceMp3TermResource()

public actual fun sceMp3Init(handle: Mp3Handle): Int =
    libcPspSceMp3Init(handle.value)

public actual fun sceMp3Decode(handle: Mp3Handle, dst: MutPtr): Int =
    libcPspSceMp3Decode(handle.value, dst.rawAddress.toCPointer<ByteVar>())

public actual fun sceMp3GetInfoToAddStreamData(handle: Mp3Handle, dst: MutPtr, toWrite: MutPtr, srcPos: MutPtr): Int =
    libcPspSceMp3GetInfoToAddStreamData(handle.value, dst.rawAddress.toCPointer<ByteVar>(), toWrite.rawAddress.toCPointer<ByteVar>(), srcPos.rawAddress.toCPointer<ByteVar>())

public actual fun sceMp3NotifyAddStreamData(handle: Mp3Handle, size: Int): Int =
    libcPspSceMp3NotifyAddStreamData(handle.value, size)

public actual fun sceMp3CheckStreamDataNeeded(handle: Mp3Handle): Int =
    libcPspSceMp3CheckStreamDataNeeded(handle.value)

public actual fun sceMp3SetLoopNum(handle: Mp3Handle, loop: Int): Int =
    libcPspSceMp3SetLoopNum(handle.value, loop)

public actual fun sceMp3GetLoopNum(handle: Mp3Handle): Int =
    libcPspSceMp3GetLoopNum(handle.value)

public actual fun sceMp3GetSumDecodedSample(handle: Mp3Handle): Int =
    libcPspSceMp3GetSumDecodedSample(handle.value)

public actual fun sceMp3GetMaxOutputSample(handle: Mp3Handle): Int =
    libcPspSceMp3GetMaxOutputSample(handle.value)

public actual fun sceMp3GetSamplingRate(handle: Mp3Handle): Int =
    libcPspSceMp3GetSamplingRate(handle.value)

public actual fun sceMp3GetBitRate(handle: Mp3Handle): Int =
    libcPspSceMp3GetBitRate(handle.value)

public actual fun sceMp3GetMp3ChannelNum(handle: Mp3Handle): Int =
    libcPspSceMp3GetMp3ChannelNum(handle.value)

public actual fun sceMp3ResetPlayPosition(handle: Mp3Handle): Int =
    libcPspSceMp3ResetPlayPosition(handle.value)

public actual fun sceRegOpenRegistry(reg: MutPtr, mode: Int, handle: MutPtr): Int =
    libcPspSceRegOpenRegistry(reg.rawAddress.toCPointer<ByteVar>(), mode, handle.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegFlushRegistry(handle: RegHandle): Int =
    libcPspSceRegFlushRegistry(handle.value)

public actual fun sceRegCloseRegistry(handle: RegHandle): Int =
    libcPspSceRegCloseRegistry(handle.value)

public actual fun sceRegOpenCategory(handle: RegHandle, name: ConstPtr, mode: Int, dirHandle: MutPtr): Int =
    libcPspSceRegOpenCategory(handle.value, name.rawAddress.toCPointer<ByteVar>(), mode, dirHandle.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegRemoveCategory(handle: RegHandle, name: ConstPtr): Int =
    libcPspSceRegRemoveCategory(handle.value, name.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegCloseCategory(dirHandle: RegHandle): Int =
    libcPspSceRegCloseCategory(dirHandle.value)

public actual fun sceRegFlushCategory(dirHandle: RegHandle): Int =
    libcPspSceRegFlushCategory(dirHandle.value)

public actual fun sceRegGetKeyInfo(dirHandle: RegHandle, name: ConstPtr, keyHandle: MutPtr, type: MutPtr, size: MutPtr): Int =
    libcPspSceRegGetKeyInfo(dirHandle.value, name.rawAddress.toCPointer<ByteVar>(), keyHandle.rawAddress.toCPointer<ByteVar>(), type.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegGetKeyInfoByName(dirHandle: RegHandle, name: ConstPtr, type: MutPtr, size: MutPtr): Int =
    libcPspSceRegGetKeyInfoByName(dirHandle.value, name.rawAddress.toCPointer<ByteVar>(), type.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegGetKeyValue(dirHandle: RegHandle, keyHandle: RegHandle, buf: MutPtr, size: Usize): Int =
    libcPspSceRegGetKeyValue(dirHandle.value, keyHandle.value, buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceRegGetKeyValueByName(dirHandle: RegHandle, name: ConstPtr, buf: MutPtr, size: Usize): Int =
    libcPspSceRegGetKeyValueByName(dirHandle.value, name.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceRegSetKeyValue(dirHandle: RegHandle, name: ConstPtr, buf: ConstPtr, size: Usize): Int =
    libcPspSceRegSetKeyValue(dirHandle.value, name.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), size.toULong())

public actual fun sceRegGetKeysNum(dirHandle: RegHandle, num: MutPtr): Int =
    libcPspSceRegGetKeysNum(dirHandle.value, num.rawAddress.toCPointer<ByteVar>())

public actual fun sceRegGetKeys(dirHandle: RegHandle, buf: MutPtr, num: Int): Int =
    libcPspSceRegGetKeys(dirHandle.value, buf.rawAddress.toCPointer<ByteVar>(), num)

public actual fun sceRegCreateKey(dirHandle: RegHandle, name: ConstPtr, type: Int, size: Usize): Int =
    libcPspSceRegCreateKey(dirHandle.value, name.rawAddress.toCPointer<ByteVar>(), type, size.toULong())

public actual fun sceRegRemoveRegistry(key: MutPtr): Int =
    libcPspSceRegRemoveRegistry(key.rawAddress.toCPointer<ByteVar>())

public actual fun sceOpenPSIDGetOpenPSID(openpsid: MutPtr): Int =
    libcPspSceOpenPSIDGetOpenPSID(openpsid.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityMsgDialogInitStart(params: MutPtr): Int =
    libcPspSceUtilityMsgDialogInitStart(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityMsgDialogShutdownStart() {
    libcPspSceUtilityMsgDialogShutdownStart()
}

public actual fun sceUtilityMsgDialogGetStatus(): Int =
    libcPspSceUtilityMsgDialogGetStatus()

public actual fun sceUtilityMsgDialogUpdate(n: Int) {
    libcPspSceUtilityMsgDialogUpdate(n)
}

public actual fun sceUtilityMsgDialogAbort(): Int =
    libcPspSceUtilityMsgDialogAbort()

public actual fun sceUtilityNetconfInitStart(data: MutPtr): Int =
    libcPspSceUtilityNetconfInitStart(data.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityNetconfShutdownStart(): Int =
    libcPspSceUtilityNetconfShutdownStart()

public actual fun sceUtilityNetconfUpdate(unknown: Int): Int =
    libcPspSceUtilityNetconfUpdate(unknown)

public actual fun sceUtilityNetconfGetStatus(): Int =
    libcPspSceUtilityNetconfGetStatus()

public actual fun sceUtilityCheckNetParam(id: Int): Int =
    libcPspSceUtilityCheckNetParam(id)

public actual fun sceUtilityGetNetParam(conf: Int, param: NetParam, data: MutPtr): Int =
    libcPspSceUtilityGetNetParam(conf, param.toUInt(), data.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilitySavedataInitStart(params: MutPtr): Int =
    libcPspSceUtilitySavedataInitStart(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilitySavedataGetStatus(): Int =
    libcPspSceUtilitySavedataGetStatus()

public actual fun sceUtilitySavedataShutdownStart(): Int =
    libcPspSceUtilitySavedataShutdownStart()

public actual fun sceUtilitySavedataUpdate(unknown: Int) {
    libcPspSceUtilitySavedataUpdate(unknown)
}

public actual fun sceUtilityGameSharingInitStart(params: MutPtr): Int =
    libcPspSceUtilityGameSharingInitStart(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityGameSharingShutdownStart() {
    libcPspSceUtilityGameSharingShutdownStart()
}

public actual fun sceUtilityGameSharingGetStatus(): Int =
    libcPspSceUtilityGameSharingGetStatus()

public actual fun sceUtilityGameSharingUpdate(n: Int) {
    libcPspSceUtilityGameSharingUpdate(n)
}

public actual fun sceUtilityHtmlViewerInitStart(params: MutPtr): Int =
    libcPspSceUtilityHtmlViewerInitStart(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityHtmlViewerShutdownStart(): Int =
    libcPspSceUtilityHtmlViewerShutdownStart()

public actual fun sceUtilityHtmlViewerUpdate(n: Int): Int =
    libcPspSceUtilityHtmlViewerUpdate(n)

public actual fun sceUtilityHtmlViewerGetStatus(): Int =
    libcPspSceUtilityHtmlViewerGetStatus()

public actual fun sceUtilitySetSystemParamInt(id: SystemParamId, value: Int): Int =
    libcPspSceUtilitySetSystemParamInt(id.toUInt(), value)

public actual fun sceUtilitySetSystemParamString(id: SystemParamId, str: ConstPtr): Int =
    libcPspSceUtilitySetSystemParamString(id.toUInt(), str.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityGetSystemParamInt(id: SystemParamId, value: MutPtr): Int =
    libcPspSceUtilityGetSystemParamInt(id.toUInt(), value.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityGetSystemParamString(id: SystemParamId, str: MutPtr, len: Int): Int =
    libcPspSceUtilityGetSystemParamString(id.toUInt(), str.rawAddress.toCPointer<ByteVar>(), len)

public actual fun sceUtilityOskInitStart(params: MutPtr): Int =
    libcPspSceUtilityOskInitStart(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityOskShutdownStart(): Int =
    libcPspSceUtilityOskShutdownStart()

public actual fun sceUtilityOskUpdate(n: Int): Int =
    libcPspSceUtilityOskUpdate(n)

public actual fun sceUtilityOskGetStatus(): Int =
    libcPspSceUtilityOskGetStatus()

public actual fun sceUtilityLoadNetModule(module: NetModule): Int =
    libcPspSceUtilityLoadNetModule(module.toUInt())

public actual fun sceUtilityUnloadNetModule(module: NetModule): Int =
    libcPspSceUtilityUnloadNetModule(module.toUInt())

public actual fun sceUtilityLoadAvModule(module: AvModule): Int =
    libcPspSceUtilityLoadAvModule(module.toUInt())

public actual fun sceUtilityUnloadAvModule(module: AvModule): Int =
    libcPspSceUtilityUnloadAvModule(module.toUInt())

public actual fun sceUtilityLoadUsbModule(module: UsbModule): Int =
    libcPspSceUtilityLoadUsbModule(module.toUInt())

public actual fun sceUtilityUnloadUsbModule(module: UsbModule): Int =
    libcPspSceUtilityUnloadUsbModule(module.toUInt())

public actual fun sceUtilityLoadModule(module: Module): Int =
    libcPspSceUtilityLoadModule(module.toUInt())

public actual fun sceUtilityUnloadModule(module: Module): Int =
    libcPspSceUtilityUnloadModule(module.toUInt())

public actual fun sceUtilityCreateNetParam(conf: Int): Int =
    libcPspSceUtilityCreateNetParam(conf)

public actual fun sceUtilitySetNetParam(param: NetParam, value: ConstPtr): Int =
    libcPspSceUtilitySetNetParam(param.toUInt(), value.rawAddress.toCPointer<ByteVar>())

public actual fun sceUtilityCopyNetParam(src: Int, dest: Int): Int =
    libcPspSceUtilityCopyNetParam(src, dest)

public actual fun sceUtilityDeleteNetParam(conf: Int): Int =
    libcPspSceUtilityDeleteNetParam(conf)

public actual fun sceNetInit(poolsize: Int, calloutprio: Int, calloutstack: Int, netintrprio: Int, netintrstack: Int): Int =
    libcPspSceNetInit(poolsize, calloutprio, calloutstack, netintrprio, netintrstack)

public actual fun sceNetTerm(): Int =
    libcPspSceNetTerm()

public actual fun sceNetFreeThreadinfo(thid: Int): Int =
    libcPspSceNetFreeThreadinfo(thid)

public actual fun sceNetThreadAbort(thid: Int): Int =
    libcPspSceNetThreadAbort(thid)

public actual fun sceNetEtherStrton(name: MutPtr, mac: MutPtr) {
    libcPspSceNetEtherStrton(name.rawAddress.toCPointer<ByteVar>(), mac.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceNetEtherNtostr(mac: MutPtr, name: MutPtr) {
    libcPspSceNetEtherNtostr(mac.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())
}

public actual fun sceNetGetLocalEtherAddr(mac: MutPtr): Int =
    libcPspSceNetGetLocalEtherAddr(mac.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetGetMallocStat(stat: MutPtr): Int =
    libcPspSceNetGetMallocStat(stat.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlInit(stacksize: Int, priority: Int, adhocId: MutPtr): Int =
    libcPspSceNetAdhocctlInit(stacksize, priority, adhocId.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlTerm(): Int =
    libcPspSceNetAdhocctlTerm()

public actual fun sceNetAdhocctlConnect(name: ConstPtr): Int =
    libcPspSceNetAdhocctlConnect(name.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlDisconnect(): Int =
    libcPspSceNetAdhocctlDisconnect()

public actual fun sceNetAdhocctlGetState(event: MutPtr): Int =
    libcPspSceNetAdhocctlGetState(event.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlCreate(name: ConstPtr): Int =
    libcPspSceNetAdhocctlCreate(name.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlJoin(scaninfo: MutPtr): Int =
    libcPspSceNetAdhocctlJoin(scaninfo.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlGetAdhocId(id: MutPtr): Int =
    libcPspSceNetAdhocctlGetAdhocId(id.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlCreateEnterGameMode(name: ConstPtr, unknown: Int, num: Int, macs: MutPtr, timeout: UInt, unknown2: Int): Int =
    libcPspSceNetAdhocctlCreateEnterGameMode(name.rawAddress.toCPointer<ByteVar>(), unknown, num, macs.rawAddress.toCPointer<ByteVar>(), timeout, unknown2)

public actual fun sceNetAdhocctlJoinEnterGameMode(name: ConstPtr, hostmac: MutPtr, timeout: UInt, unknown: Int): Int =
    libcPspSceNetAdhocctlJoinEnterGameMode(name.rawAddress.toCPointer<ByteVar>(), hostmac.rawAddress.toCPointer<ByteVar>(), timeout, unknown)

public actual fun sceNetAdhocctlGetGameModeInfo(gamemodeinfo: MutPtr): Int =
    libcPspSceNetAdhocctlGetGameModeInfo(gamemodeinfo.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlExitGameMode(): Int =
    libcPspSceNetAdhocctlExitGameMode()

public actual fun sceNetAdhocctlGetPeerList(length: MutPtr, buf: MutPtr): Int =
    libcPspSceNetAdhocctlGetPeerList(length.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlGetPeerInfo(mac: MutPtr, size: Int, peerinfo: MutPtr): Int =
    libcPspSceNetAdhocctlGetPeerInfo(mac.rawAddress.toCPointer<ByteVar>(), size, peerinfo.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlScan(): Int =
    libcPspSceNetAdhocctlScan()

public actual fun sceNetAdhocctlGetScanInfo(length: MutPtr, buf: MutPtr): Int =
    libcPspSceNetAdhocctlGetScanInfo(length.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlAddHandler(handler: CFnPtr?, unknown: MutPtr): Int =
    libcPspSceNetAdhocctlAddHandler((handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), unknown.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlDelHandler(id: Int): Int =
    libcPspSceNetAdhocctlDelHandler(id)

public actual fun sceNetAdhocctlGetNameByAddr(mac: MutPtr, nickname: MutPtr): Int =
    libcPspSceNetAdhocctlGetNameByAddr(mac.rawAddress.toCPointer<ByteVar>(), nickname.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlGetAddrByName(nickname: MutPtr, length: MutPtr, buf: MutPtr): Int =
    libcPspSceNetAdhocctlGetAddrByName(nickname.rawAddress.toCPointer<ByteVar>(), length.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocctlGetParameter(params: MutPtr): Int =
    libcPspSceNetAdhocctlGetParameter(params.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocInit(): Int =
    libcPspSceNetAdhocInit()

public actual fun sceNetAdhocTerm(): Int =
    libcPspSceNetAdhocTerm()

public actual fun sceNetAdhocPdpCreate(mac: MutPtr, port: UShort, bufSize: UInt, unk1: Int): Int =
    libcPspSceNetAdhocPdpCreate(mac.rawAddress.toCPointer<ByteVar>(), port, bufSize, unk1)

public actual fun sceNetAdhocPdpDelete(id: Int, unk1: Int): Int =
    libcPspSceNetAdhocPdpDelete(id, unk1)

public actual fun sceNetAdhocPdpSend(id: Int, destMacAddr: MutPtr, port: UShort, data: MutPtr, len: UInt, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPdpSend(id, destMacAddr.rawAddress.toCPointer<ByteVar>(), port, data.rawAddress.toCPointer<ByteVar>(), len, timeout, nonblock)

public actual fun sceNetAdhocPdpRecv(id: Int, srcMacAddr: MutPtr, port: MutPtr, data: MutPtr, dataLength: MutPtr, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPdpRecv(id, srcMacAddr.rawAddress.toCPointer<ByteVar>(), port.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), dataLength.rawAddress.toCPointer<ByteVar>(), timeout, nonblock)

public actual fun sceNetAdhocGetPdpStat(size: MutPtr, stat: MutPtr): Int =
    libcPspSceNetAdhocGetPdpStat(size.rawAddress.toCPointer<ByteVar>(), stat.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocGameModeCreateMaster(data: MutPtr, size: Int): Int =
    libcPspSceNetAdhocGameModeCreateMaster(data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceNetAdhocGameModeCreateReplica(mac: MutPtr, data: MutPtr, size: Int): Int =
    libcPspSceNetAdhocGameModeCreateReplica(mac.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), size)

public actual fun sceNetAdhocGameModeUpdateMaster(): Int =
    libcPspSceNetAdhocGameModeUpdateMaster()

public actual fun sceNetAdhocGameModeUpdateReplica(id: Int, unk1: Int): Int =
    libcPspSceNetAdhocGameModeUpdateReplica(id, unk1)

public actual fun sceNetAdhocGameModeDeleteMaster(): Int =
    libcPspSceNetAdhocGameModeDeleteMaster()

public actual fun sceNetAdhocGameModeDeleteReplica(id: Int): Int =
    libcPspSceNetAdhocGameModeDeleteReplica(id)

public actual fun sceNetAdhocPtpOpen(srcmac: MutPtr, srcport: UShort, destmac: MutPtr, destport: UShort, bufSize: UInt, delay: UInt, count: Int, unk1: Int): Int =
    libcPspSceNetAdhocPtpOpen(srcmac.rawAddress.toCPointer<ByteVar>(), srcport, destmac.rawAddress.toCPointer<ByteVar>(), destport, bufSize, delay, count, unk1)

public actual fun sceNetAdhocPtpConnect(id: Int, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPtpConnect(id, timeout, nonblock)

public actual fun sceNetAdhocPtpListen(srcmac: MutPtr, srcport: UShort, bufSize: UInt, delay: UInt, count: Int, queue: Int, unk1: Int): Int =
    libcPspSceNetAdhocPtpListen(srcmac.rawAddress.toCPointer<ByteVar>(), srcport, bufSize, delay, count, queue, unk1)

public actual fun sceNetAdhocPtpAccept(id: Int, mac: MutPtr, port: MutPtr, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPtpAccept(id, mac.rawAddress.toCPointer<ByteVar>(), port.rawAddress.toCPointer<ByteVar>(), timeout, nonblock)

public actual fun sceNetAdhocPtpSend(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPtpSend(id, data.rawAddress.toCPointer<ByteVar>(), dataSize.rawAddress.toCPointer<ByteVar>(), timeout, nonblock)

public actual fun sceNetAdhocPtpRecv(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPtpRecv(id, data.rawAddress.toCPointer<ByteVar>(), dataSize.rawAddress.toCPointer<ByteVar>(), timeout, nonblock)

public actual fun sceNetAdhocPtpFlush(id: Int, timeout: UInt, nonblock: Int): Int =
    libcPspSceNetAdhocPtpFlush(id, timeout, nonblock)

public actual fun sceNetAdhocPtpClose(id: Int, unk1: Int): Int =
    libcPspSceNetAdhocPtpClose(id, unk1)

public actual fun sceNetAdhocGetPtpStat(size: MutPtr, stat: MutPtr): Int =
    libcPspSceNetAdhocGetPtpStat(size.rawAddress.toCPointer<ByteVar>(), stat.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingInit(memsize: Int): Int =
    libcPspSceNetAdhocMatchingInit(memsize)

public actual fun sceNetAdhocMatchingTerm(): Int =
    libcPspSceNetAdhocMatchingTerm()

public actual fun sceNetAdhocMatchingCreate(mode: AdhocMatchingMode, maxPeers: Int, port: UShort, bufSize: Int, helloDelay: UInt, pingDelay: UInt, initCount: Int, msgDelay: UInt, callback: CFnPtr?): Int =
    libcPspSceNetAdhocMatchingCreate(mode.toUInt(), maxPeers, port, bufSize, helloDelay, pingDelay, initCount, msgDelay, (callback?.rawAddress ?: 0L).toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingDelete(matchingId: Int): Int =
    libcPspSceNetAdhocMatchingDelete(matchingId)

public actual fun sceNetAdhocMatchingStart(matchingId: Int, evthPri: Int, evthStack: Int, inthPri: Int, inthStack: Int, optLen: Int, optData: MutPtr): Int =
    libcPspSceNetAdhocMatchingStart(matchingId, evthPri, evthStack, inthPri, inthStack, optLen, optData.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingStop(matchingId: Int): Int =
    libcPspSceNetAdhocMatchingStop(matchingId)

public actual fun sceNetAdhocMatchingSelectTarget(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    libcPspSceNetAdhocMatchingSelectTarget(matchingId, mac.rawAddress.toCPointer<ByteVar>(), optLen, optData.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingCancelTarget(matchingId: Int, mac: MutPtr): Int =
    libcPspSceNetAdhocMatchingCancelTarget(matchingId, mac.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingCancelTargetWithOpt(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    libcPspSceNetAdhocMatchingCancelTargetWithOpt(matchingId, mac.rawAddress.toCPointer<ByteVar>(), optLen, optData.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingSendData(matchingId: Int, mac: MutPtr, dataLen: Int, data: MutPtr): Int =
    libcPspSceNetAdhocMatchingSendData(matchingId, mac.rawAddress.toCPointer<ByteVar>(), dataLen, data.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingAbortSendData(matchingId: Int, mac: MutPtr): Int =
    libcPspSceNetAdhocMatchingAbortSendData(matchingId, mac.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingSetHelloOpt(matchingId: Int, optLen: Int, optData: MutPtr): Int =
    libcPspSceNetAdhocMatchingSetHelloOpt(matchingId, optLen, optData.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingGetHelloOpt(matchingId: Int, optLen: MutPtr, optData: MutPtr): Int =
    libcPspSceNetAdhocMatchingGetHelloOpt(matchingId, optLen.rawAddress.toCPointer<ByteVar>(), optData.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingGetMembers(matchingId: Int, length: MutPtr, buf: MutPtr): Int =
    libcPspSceNetAdhocMatchingGetMembers(matchingId, length.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetAdhocMatchingGetPoolMaxAlloc(): Int =
    libcPspSceNetAdhocMatchingGetPoolMaxAlloc()

public actual fun sceNetAdhocMatchingGetPoolStat(poolstat: MutPtr): Int =
    libcPspSceNetAdhocMatchingGetPoolStat(poolstat.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetApctlInit(stackSize: Int, initPriority: Int): Int =
    libcPspSceNetApctlInit(stackSize, initPriority)

public actual fun sceNetApctlTerm(): Int =
    libcPspSceNetApctlTerm()

public actual fun sceNetApctlGetInfo(code: ApctlInfo, pinfo: MutPtr): Int =
    libcPspSceNetApctlGetInfo(code.toUInt(), pinfo.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetApctlAddHandler(handler: CFnPtr?, parg: MutPtr): Int =
    libcPspSceNetApctlAddHandler((handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), parg.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetApctlDelHandler(handlerId: Int): Int =
    libcPspSceNetApctlDelHandler(handlerId)

public actual fun sceNetApctlConnect(connIndex: Int): Int =
    libcPspSceNetApctlConnect(connIndex)

public actual fun sceNetApctlDisconnect(): Int =
    libcPspSceNetApctlDisconnect()

public actual fun sceNetApctlGetState(pstate: MutPtr): Int =
    libcPspSceNetApctlGetState(pstate.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetInetInit(): Int =
    libcPspSceNetInetInit()

public actual fun sceNetInetTerm(): Int =
    libcPspSceNetInetTerm()

public actual fun sceNetInetAccept(s: Int, addr: MutPtr, addrLen: MutPtr): Int =
    libcPspSceNetInetAccept(s, addr.rawAddress.toCPointer<ByteVar>(), addrLen.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetInetBind(s: Int, myAddr: ConstPtr, addrLen: SocklenT): Int =
    libcPspSceNetInetBind(s, myAddr.rawAddress.toCPointer<ByteVar>(), addrLen)

public actual fun sceNetInetConnect(s: Int, servAddr: ConstPtr, addrLen: SocklenT): Int =
    libcPspSceNetInetConnect(s, servAddr.rawAddress.toCPointer<ByteVar>(), addrLen)

public actual fun sceNetInetGetsockopt(s: Int, level: Int, optName: Int, optVal: MutPtr, optlEn: MutPtr): Int =
    libcPspSceNetInetGetsockopt(s, level, optName, optVal.rawAddress.toCPointer<ByteVar>(), optlEn.rawAddress.toCPointer<ByteVar>())

public actual fun sceNetInetListen(s: Int, backlog: Int): Int =
    libcPspSceNetInetListen(s, backlog)

public actual fun sceNetInetRecv(s: Int, buf: MutPtr, len: Usize, flags: Int): Usize =
    libcPspSceNetInetRecv(s, buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags).toUsize()

public actual fun sceNetInetRecvfrom(s: Int, buf: MutPtr, flags: Usize, arg1: Int, from: MutPtr, fromLen: MutPtr): Usize =
    libcPspSceNetInetRecvfrom(s, buf.rawAddress.toCPointer<ByteVar>(), flags.toULong(), arg1, from.rawAddress.toCPointer<ByteVar>(), fromLen.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun sceNetInetSend(s: Int, buf: ConstPtr, len: Usize, flags: Int): Usize =
    libcPspSceNetInetSend(s, buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags).toUsize()

public actual fun sceNetInetSendto(s: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, toLen: SocklenT): Usize =
    libcPspSceNetInetSendto(s, buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags, to.rawAddress.toCPointer<ByteVar>(), toLen).toUsize()

public actual fun sceNetInetSetsockopt(s: Int, level: Int, optName: Int, optVal: ConstPtr, optLen: SocklenT): Int =
    libcPspSceNetInetSetsockopt(s, level, optName, optVal.rawAddress.toCPointer<ByteVar>(), optLen)

public actual fun sceNetInetShutdown(s: Int, how: Int): Int =
    libcPspSceNetInetShutdown(s, how)

public actual fun sceNetInetSocket(domain: Int, type: Int, protocol: Int): Int =
    libcPspSceNetInetSocket(domain, type, protocol)

public actual fun sceNetInetClose(s: Int): Int =
    libcPspSceNetInetClose(s)

public actual fun sceNetInetGetErrno(): Int =
    libcPspSceNetInetGetErrno()

public actual fun sceSslInit(unknown1: Int): Int =
    libcPspSceSslInit(unknown1)

public actual fun sceSslEnd(): Int =
    libcPspSceSslEnd()

public actual fun sceSslGetUsedMemoryMax(memory: MutPtr): Int =
    libcPspSceSslGetUsedMemoryMax(memory.rawAddress.toCPointer<ByteVar>())

public actual fun sceSslGetUsedMemoryCurrent(memory: MutPtr): Int =
    libcPspSceSslGetUsedMemoryCurrent(memory.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpInit(unknown1: UInt): Int =
    libcPspSceHttpInit(unknown1)

public actual fun sceHttpEnd(): Int =
    libcPspSceHttpEnd()

public actual fun sceHttpCreateTemplate(agent: MutPtr, unknown1: Int, unknown2: Int): Int =
    libcPspSceHttpCreateTemplate(agent.rawAddress.toCPointer<ByteVar>(), unknown1, unknown2)

public actual fun sceHttpDeleteTemplate(templateid: Int): Int =
    libcPspSceHttpDeleteTemplate(templateid)

public actual fun sceHttpCreateConnection(templateid: Int, host: MutPtr, unknown1: MutPtr, port: UShort, unknown2: Int): Int =
    libcPspSceHttpCreateConnection(templateid, host.rawAddress.toCPointer<ByteVar>(), unknown1.rawAddress.toCPointer<ByteVar>(), port, unknown2)

public actual fun sceHttpCreateConnectionWithURL(templateid: Int, url: ConstPtr, unknown1: Int): Int =
    libcPspSceHttpCreateConnectionWithURL(templateid, url.rawAddress.toCPointer<ByteVar>(), unknown1)

public actual fun sceHttpDeleteConnection(connectionId: Int): Int =
    libcPspSceHttpDeleteConnection(connectionId)

public actual fun sceHttpCreateRequest(connectionId: Int, method: HttpMethod, path: MutPtr, contentLength: ULong): Int =
    libcPspSceHttpCreateRequest(connectionId, method.toUInt(), path.rawAddress.toCPointer<ByteVar>(), contentLength)

public actual fun sceHttpCreateRequestWithURL(connectionId: Int, method: HttpMethod, url: MutPtr, contentLength: ULong): Int =
    libcPspSceHttpCreateRequestWithURL(connectionId, method.toUInt(), url.rawAddress.toCPointer<ByteVar>(), contentLength)

public actual fun sceHttpDeleteRequest(requestId: Int): Int =
    libcPspSceHttpDeleteRequest(requestId)

public actual fun sceHttpSendRequest(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    libcPspSceHttpSendRequest(requestId, data.rawAddress.toCPointer<ByteVar>(), dataSize)

public actual fun sceHttpAbortRequest(requestId: Int): Int =
    libcPspSceHttpAbortRequest(requestId)

public actual fun sceHttpReadData(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    libcPspSceHttpReadData(requestId, data.rawAddress.toCPointer<ByteVar>(), dataSize)

public actual fun sceHttpGetContentLength(requestId: Int, contentLength: MutPtr): Int =
    libcPspSceHttpGetContentLength(requestId, contentLength.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpGetStatusCode(requestId: Int, statusCode: MutPtr): Int =
    libcPspSceHttpGetStatusCode(requestId, statusCode.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpSetResolveTimeOut(id: Int, timeout: UInt): Int =
    libcPspSceHttpSetResolveTimeOut(id, timeout)

public actual fun sceHttpSetResolveRetry(id: Int, count: Int): Int =
    libcPspSceHttpSetResolveRetry(id, count)

public actual fun sceHttpSetConnectTimeOut(id: Int, timeout: UInt): Int =
    libcPspSceHttpSetConnectTimeOut(id, timeout)

public actual fun sceHttpSetSendTimeOut(id: Int, timeout: UInt): Int =
    libcPspSceHttpSetSendTimeOut(id, timeout)

public actual fun sceHttpSetRecvTimeOut(id: Int, timeout: UInt): Int =
    libcPspSceHttpSetRecvTimeOut(id, timeout)

public actual fun sceHttpEnableKeepAlive(id: Int): Int =
    libcPspSceHttpEnableKeepAlive(id)

public actual fun sceHttpDisableKeepAlive(id: Int): Int =
    libcPspSceHttpDisableKeepAlive(id)

public actual fun sceHttpEnableRedirect(id: Int): Int =
    libcPspSceHttpEnableRedirect(id)

public actual fun sceHttpDisableRedirect(id: Int): Int =
    libcPspSceHttpDisableRedirect(id)

public actual fun sceHttpEnableCookie(id: Int): Int =
    libcPspSceHttpEnableCookie(id)

public actual fun sceHttpDisableCookie(id: Int): Int =
    libcPspSceHttpDisableCookie(id)

public actual fun sceHttpSaveSystemCookie(): Int =
    libcPspSceHttpSaveSystemCookie()

public actual fun sceHttpLoadSystemCookie(): Int =
    libcPspSceHttpLoadSystemCookie()

public actual fun sceHttpAddExtraHeader(id: Int, name: MutPtr, value: MutPtr, unknown1: Int): Int =
    libcPspSceHttpAddExtraHeader(id, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), unknown1)

public actual fun sceHttpDeleteHeader(id: Int, name: ConstPtr): Int =
    libcPspSceHttpDeleteHeader(id, name.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpsInit(unknown1: Int, unknown2: Int, unknown3: Int, unknown4: Int): Int =
    libcPspSceHttpsInit(unknown1, unknown2, unknown3, unknown4)

public actual fun sceHttpsEnd(): Int =
    libcPspSceHttpsEnd()

public actual fun sceHttpsLoadDefaultCert(unknown1: Int, unknown2: Int): Int =
    libcPspSceHttpsLoadDefaultCert(unknown1, unknown2)

public actual fun sceHttpDisableAuth(id: Int): Int =
    libcPspSceHttpDisableAuth(id)

public actual fun sceHttpDisableCache(id: Int): Int =
    libcPspSceHttpDisableCache(id)

public actual fun sceHttpEnableAuth(id: Int): Int =
    libcPspSceHttpEnableAuth(id)

public actual fun sceHttpEnableCache(id: Int): Int =
    libcPspSceHttpEnableCache(id)

public actual fun sceHttpEndCache(): Int =
    libcPspSceHttpEndCache()

public actual fun sceHttpGetAllHeader(request: Int, header: MutPtr, headerSize: MutPtr): Int =
    libcPspSceHttpGetAllHeader(request, header.rawAddress.toCPointer<ByteVar>(), headerSize.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpGetNetworkErrno(request: Int, errNum: MutPtr): Int =
    libcPspSceHttpGetNetworkErrno(request, errNum.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpGetProxy(id: Int, activateFlag: MutPtr, mode: MutPtr, proxyHost: MutPtr, len: Usize, proxyPort: MutPtr): Int =
    libcPspSceHttpGetProxy(id, activateFlag.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), proxyHost.rawAddress.toCPointer<ByteVar>(), len.toULong(), proxyPort.rawAddress.toCPointer<ByteVar>())

public actual fun sceHttpInitCache(maxSize: Usize): Int =
    libcPspSceHttpInitCache(maxSize.toULong())

public actual fun sceHttpSetAuthInfoCB(id: Int, cbfunc: CFnPtr?): Int =
    libcPspSceHttpSetAuthInfoCB(id, (cbfunc?.rawAddress ?: 0L).toCPointer<ByteVar>())

public actual fun sceHttpSetProxy(id: Int, activateFlag: Int, mode: Int, newProxyHost: ConstPtr, newProxyPort: UShort): Int =
    libcPspSceHttpSetProxy(id, activateFlag, mode, newProxyHost.rawAddress.toCPointer<ByteVar>(), newProxyPort)

public actual fun sceHttpSetResHeaderMaxSize(id: Int, headerSize: UInt): Int =
    libcPspSceHttpSetResHeaderMaxSize(id, headerSize)

public actual fun sceHttpSetMallocFunction(mallocFunc: CFnPtr?, freeFunc: CFnPtr?, reallocFunc: CFnPtr?): Int =
    libcPspSceHttpSetMallocFunction((mallocFunc?.rawAddress ?: 0L).toCPointer<ByteVar>(), (freeFunc?.rawAddress ?: 0L).toCPointer<ByteVar>(), (reallocFunc?.rawAddress ?: 0L).toCPointer<ByteVar>())

public actual fun sceNetResolverInit(): Int =
    libcPspSceNetResolverInit()

public actual fun sceNetResolverCreate(rid: MutPtr, buf: MutPtr, bufLength: UInt): Int =
    libcPspSceNetResolverCreate(rid.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), bufLength)

public actual fun sceNetResolverDelete(rid: Int): Int =
    libcPspSceNetResolverDelete(rid)

public actual fun sceNetResolverStartNtoA(rid: Int, hostname: ConstPtr, addr: MutPtr, timeout: UInt, retry: Int): Int =
    libcPspSceNetResolverStartNtoA(rid, hostname.rawAddress.toCPointer<ByteVar>(), addr.rawAddress.toCPointer<ByteVar>(), timeout, retry)

public actual fun sceNetResolverStartAtoN(rid: Int, addr: ConstPtr, hostname: MutPtr, hostnameLen: UInt, timeout: UInt, retry: Int): Int =
    libcPspSceNetResolverStartAtoN(rid, addr.rawAddress.toCPointer<ByteVar>(), hostname.rawAddress.toCPointer<ByteVar>(), hostnameLen, timeout, retry)

public actual fun sceNetResolverStop(rid: Int): Int =
    libcPspSceNetResolverStop(rid)

public actual fun sceNetResolverTerm(): Int =
    libcPspSceNetResolverTerm()
