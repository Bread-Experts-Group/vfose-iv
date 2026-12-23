package org.bread_experts_group.poc

import org.bread_experts_group.bread_systems_library.generic.io.output.DataOutput
import org.bread_experts_group.bread_systems_library.generic.io.output.FlushingWriter
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.file.Files
import java.nio.file.StandardOpenOption
import kotlin.io.path.Path
import kotlin.math.min
import kotlin.random.Random

class USBFlashingFormat2File {
    private val blocks = mutableMapOf<UInt, ByteArray>()
    fun addBlock(
        address: UInt,
        data: ByteArray
    ) {
        if (data.isEmpty()) return
        for ((blockAddress, bytes) in blocks) {
            when (blockAddress.compareTo(address)) {
                -1 -> {
                    if (blockAddress + bytes.size.toUInt() > address)
                        throw IllegalArgumentException("$address occupied by (${bytes.size}) ${bytes.toHexString()}")
                    continue
                }
                0 -> throw IllegalArgumentException("$address occupied by (${bytes.size}) ${bytes.toHexString()}")
                1 -> if (blockAddress - address >= data.size.toUInt()) break
            }
        }
        blocks[address] = data
    }

    fun build(output: DataOutput.ByteBased) {
        var totalBlocks = 0
        blocks.forEach { (_, bytes) ->
            val blocks = (if (bytes.size % 476 == 0) 0 else 1) + (bytes.size / 476)
            totalBlocks += blocks
        }
        val totalSize = totalBlocks * 512

        output.endian = ByteOrder.LITTLE_ENDIAN

        var blockNumber = 0
        blocks.forEach { (address, bytes) ->
            var offset = 0
            while (offset != bytes.size) {
                output.writeInt(0x0A324655)
                output.writeUInt(0x9E5D5157u)
                output.writeInt(0) // flags
                output.writeUInt(address + offset.toUInt())
                val written = min(bytes.size - offset, 476)
                output.writeInt(written)
                output.writeInt(blockNumber++)
                output.writeInt(totalBlocks)
                output.writeInt(totalSize)
                output.writeBytes(bytes, offset, written)
                repeat(476 - written) {
                    output.writeByte(0)
                }
                output.writeInt(0x0AB16F30)
                offset += written
            }
        }
        output.flush(true)
    }
}

fun main() {
    val file = Files.newByteChannel(
        Path("output.uf2"),
        StandardOpenOption.CREATE, StandardOpenOption.WRITE,
        StandardOpenOption.TRUNCATE_EXISTING
    )
    val buffer = ByteBuffer.allocate(512)
    val writer = FlushingWriter(buffer) {
        buffer.flip()
        file.write(buffer)
        buffer.compact()
    }

    val uf2 = USBFlashingFormat2File()
    uf2.addBlock(0x405u, Random.nextBytes(1000))
    uf2.build(writer)
}