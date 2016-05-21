package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public interface SCNInstruction {
    
    public static SCNInstruction craft(byte firstByte, SCNFile file, long end) throws IOException {
        Instruction instr = Instruction.get(firstByte);
        
        //System.out.println(instr);
        try {
            try {
                return instr.getInstruction().getConstructor(SCNFile.class, long.class).newInstance(file, end);
            }
            catch (Exception e) {
                return instr.getInstruction().getConstructor(SCNFile.class).newInstance(file);
            }
        }
        catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            System.out.println(instr + " has a malformated constructor! " + file.getChannel().position());
            e.printStackTrace();
            return null;
        }
        
    }
    
    enum Instruction {
        
        SET_SELECTION((byte) 0x10, SCNInstructionSetSelection.class), //TODO
        UNKNOWN12((byte) 0x12, SCNInstructionUnknown12.class), //TODO
        UNKNOWN13((byte) 0x13, SCNInstructionUnknown13.class),//TODO
        UNKNOWN15((byte) 0x15, SCNInstructionUnknown15.class),//TODO
        JUMP((byte) 0x16, SCNInstructionJump.class),//TODO
        UNKNOWN17((byte) 0x17, SCNInstructionUnknown17.class),//TODO
        UNKNOWN18((byte) 0x18, SCNInstructionUnknown18.class),//TODO
        IF((byte) 0x19, SCNInstructionIf.class),//TODO
        SHOW_TEXTBOX((byte) 0x1A, SCNInstructionShowTextbox.class),
        SET_DIALOG_OWNER((byte) 0x1B, SCNInstructionSetDialogOwner.class),
        SET_TRIGGER((byte) 0x1C, SCNInstructionSetTrigger.class),
        UNSET_TRIGGER((byte) 0x1D, SCNInstructionUnsetTrigger.class),
        SET_PSTAT((byte) 0x1E, SCNInstructionSetPStat.class),
        ADD_PSTAT((byte) 0x1F, SCNInstructionAddPStat.class),
        REDUCE_PSTAT((byte) 0x20, SCNInstructionReducePStat.class),
        STORE_MAPID((byte) 0x21, SCNInstructionStoreMapID.class),
        STORE_DIGIMON_TYPE((byte) 0x22, SCNInstructionStoreDigimonType.class),
        SET_INVENTORY_SIZE((byte) 0x23, SCNInstructionSetInventorySize.class),
        STORE_RANDOM((byte) 0x24, SCNInstructionStoreRandom.class),
        STORE_DATE((byte) 0x25, SCNInstructionStoreDate.class),
        SET_TEXTBOX_SIZE((byte) 0x26, SCNInstructionSetTextboxSize.class),
        FADE_OUT_HUD((byte) 0x27, SCNInstructionFadeOutHUD.class),
        GIVE_ITEM((byte) 0x28, SCNInstructionGiveItem.class),
        TAKE_ITEM((byte) 0x29, SCNInstructionRemoveItem.class),
        ADD_MONEY((byte) 0x2A, SCNInstructionAddMoney.class),
        REDUCE_MONEY((byte) 0x2B, SCNInstructionReduceMoney.class),
        //2C does not exist at all
        LEARN_MOVE((byte) 0x2D, SCNInstructionLearnMove.class),
        GIVE_CARD((byte) 0x2F, SCNInstructionGiveCard.class),
        TAKE_CARD((byte) 0x30, SCNInstructionTakeCard.class),
        SET_MERIT((byte) 0x31, SCNInstructionSetMerit.class),
        ADD_MERIT((byte) 0x32, SCNInstructionSetMerit.class),
        //33 sets merit to 0? Not very useful...
        SET_STATS((byte) 0x34, SCNInstructionSetStats.class),
        ADD_STATS((byte) 0x35, SCNInstructionAddStats.class),
        REDUCE_STATS((byte) 0x36, SCNInstructionReduceStats.class),
        ADVANCE_TO_DATE((byte) 0x37, SCNInstructionAdvanceToDate.class),
        ADD_MINUTES_TO_DATE((byte) 0x38, SCNInstructionAddMinutesToDate.class),
        STORE_DIGIMON_TYPUS((byte) 0x3F, SCNInstructionStoreDigimonTypus.class),
        LOAD_DIGIMON((byte) 0x46, SCNInstructionLoadDigimon.class),
        SET_DIGIMON((byte) 0x47, SCNInstructionSetDigimon.class),
        UNLOAD_ENTITY((byte) 0x48, SCNInstructionUnloadEntity.class),
        UNKNOWN49((byte) 0x49, SCNInstructionUnknown49.class),//TODO your Digimon walks somewhere, maybe pooping?
        UNKNOWN4A((byte) 0x4A, SCNInstructionUnknown4A.class),//TODO nothing visible happens
        WARP_TO((byte) 0x4B, SCNInstructionWarpTo.class),
        LOOK_AT((byte) 0x4C, SCNInstructionLookAt.class),
        SET_ROTATION((byte) 0x4D, SCNInstructionSetRotation.class),
        ENTITY_WALK_TO((byte) 0x4E, SCNInstructionEntityWalkTo.class),
        UNKNOWN4F((byte) 0x4F, SCNInstructionUnknown4F.class),//TODO some "move camera" function, but acts weird
        MOVE_CAMERA_TO_ENTITY((byte) 0x50, SCNInstructionMoveCameraToEntity.class),
        ENTITY_WALK_TO_ENTITY((byte) 0x51, SCNInstructionEntityWalkToEntity.class),
        ENTITY_WALK_TO_WITH_CAMERA((byte) 0x52, SCNInstructionEntityWalkToWithCamera.class),
        PLAY_ANIMATION_AT((byte) 0x53, SCNInstructionPlayAnimationAt.class),
        UNKNOWN55((byte) 0x55, SCNInstructionUnknown55.class),//TODO some values got changed but nothing observable 
        PLAY_ANIMATION((byte) 0x56, SCNInstructionPlayAnimation.class),
        SET_OBJECT_VISIBILITY((byte) 0x57, SCNInstructionSetObjectVisibility.class),
        TELEPORT((byte) 0x58, SCNInstructionTeleport.class),
        PLAY_SOUND((byte) 0x5A, SCNInstructionPlaySound.class),
        SET_BGM((byte) 0x5D, SCNInstructionSetBGM.class),
        CALL_SUBROUTINE((byte) 0x64, SCNInstructionCallSubroutine.class),
        UNKNOWN65((byte) 0x65, SCNInstructionUnknown65.class),//TODO
        START_BATTLE((byte) 0x66, SCNInstructionStartBattle.class),
        DELAY((byte) 0x67, SCNInstructionDelay.class),
        SET_TEXTBOX_AUTOCLOSE((byte) 0x68, SCNInstructionSetTexboxAutoclose.class),
        DEAL_MAP_DAMAGE((byte) 0x69, SCNInstructionDealMapDamage.class),
        SET_AUTOTALK((byte) 0x6A, SCNInstructionSetAutotalk.class),
        UNKNOWN6B((byte) 0x6B, SCNInstructionUnknown6B.class),//TODO
        MOVE_ENTITY_TO((byte) 0x6C, SCNInstructionMoveEntityTo.class),
        ROTATE_3DOBJECT((byte) 0x70, SCNInstructionRotate3DObject.class),//TODO figure out how exactly it works
        MOVE_OBJECT_TO((byte) 0x71, SCNInstructionMoveObjectTo.class),
        MOVE_ENTITY_TO_AXIS((byte) 0x72, SCNInstructionMoveEntityToAxis.class),
        MOVE_ENTITY_TO_AXIS_WITH_CAMERA((byte) 0x73, SCNInstructionMoveEntityToAxisWithCamera.class),
        SPAWN_ITEM((byte) 0x74, SCNInstructionSpawnItem.class),
        SPAWN_CHEST((byte) 0x75, SCNInstructionSpawnChest.class),
        UNKNOWN76((byte) 0x76, SCNInstructionUnknown76.class),//TODO softlocks the game in Greylords, might be different size than assumed
        UNKNOWN77((byte) 0x77, SCNInstructionUnknown77.class),//TODO
        UNKNOWN78((byte) 0x78, SCNInstructionUnknown78.class),//TODO
        UNKNOWN79((byte) 0x79, SCNInstructionUnknown79.class),//TODO nothing happened
        UNKNOWN7A((byte) 0x7A, SCNInstructionUnknown7A.class),//TODO 
        UNKNOWN7B((byte) 0x7B, SCNInstructionUnknown7B.class),//TODO call some code? horribly crashy, all found uses "kill" your Digimon
        UNKNOWN7C((byte) 0x7C, SCNInstructionUnknown7C.class),//TODO nothing happened
        SPAWN_SPRITE_AT_ENTITY((byte) 0x7E, SCNInstructionSpawnSpriteAtEntity.class),
        SET_SCRIPT((byte) 0xFB, SCNInstructionSetScript.class),//TODO
        END_SECTION((byte) 0xFE, SCNInstructionEndSection.class),//TODO
        UNKNOWNFF((byte) 0xFF, SCNInstructionUnknownFF.class);//TODO garbage section - everything in this section is unused
        
        private final byte value;
        private final Class<? extends SCNInstruction> instruction;
        
        private Instruction(byte value, Class<? extends SCNInstruction> clazz) {
            this.value = value;
            this.instruction = clazz;
        }
        
        public byte getValue() {
            return value;
        }
        
        public static Instruction get(byte value) {
            for (Instruction i : values())
                if (i.getValue() == value)
                    return i;
            
            throw new UnsupportedOperationException("No instruction for " + Integer.toHexString(Byte.toUnsignedInt(value)) + " found.");
        }
        
        public Class<? extends SCNInstruction> getInstruction() {
            return instruction;
        }
    }
}
