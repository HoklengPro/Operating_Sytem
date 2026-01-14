import matplotlib.pyplot as plt
import matplotlib.patches as mpatches
from matplotlib.patches import FancyBboxPatch, FancyArrowPatch, Circle
import matplotlib.lines as mlines

# Create figure with two subplots
fig, (ax1, ax2) = plt.subplots(1, 2, figsize=(14, 6))

# ============= LEFT DIAGRAM: DEADLOCK PROBLEM =============
ax1.set_xlim(0, 10)
ax1.set_ylim(0, 10)
ax1.axis('off')
ax1.set_title('Version 1: Deadlock Problem\n(Circular Wait)', fontsize=14, fontweight='bold', color='red')

# Thread 1
thread1_box = FancyBboxPatch((0.5, 6), 2, 1.5, boxstyle="round,pad=0.1", 
                             edgecolor='blue', facecolor='lightblue', linewidth=2)
ax1.add_patch(thread1_box)
ax1.text(1.5, 6.75, 'Thread-1', ha='center', va='center', fontsize=11, fontweight='bold')

# Thread 2
thread2_box = FancyBboxPatch((7.5, 6), 2, 1.5, boxstyle="round,pad=0.1", 
                             edgecolor='green', facecolor='lightgreen', linewidth=2)
ax1.add_patch(thread2_box)
ax1.text(8.5, 6.75, 'Thread-2', ha='center', va='center', fontsize=11, fontweight='bold')

# Account 1
acc1_box = FancyBboxPatch((0.5, 2), 2, 1.5, boxstyle="round,pad=0.1", 
                          edgecolor='orange', facecolor='lightyellow', linewidth=2)
ax1.add_patch(acc1_box)
ax1.text(1.5, 2.75, 'Account\n6005', ha='center', va='center', fontsize=10, fontweight='bold')

# Account 2
acc2_box = FancyBboxPatch((7.5, 2), 2, 1.5, boxstyle="round,pad=0.1", 
                          edgecolor='orange', facecolor='lightyellow', linewidth=2)
ax1.add_patch(acc2_box)
ax1.text(8.5, 2.75, 'Account\n6004', ha='center', va='center', fontsize=10, fontweight='bold')

# Thread 1 -> Account 1 (HOLDS)
arrow1 = FancyArrowPatch((1.5, 6), (1.5, 3.5), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='blue')
ax1.add_patch(arrow1)
ax1.text(0.3, 4.75, '✓ HOLDS', fontsize=9, color='blue', fontweight='bold', rotation=90)

# Thread 1 -> Account 2 (WAITS)
arrow2 = FancyArrowPatch((2.5, 6.5), (7.5, 3), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, 
                        color='blue', linestyle='dashed')
ax1.add_patch(arrow2)
ax1.text(4.5, 5.2, 'WAITS FOR', fontsize=9, color='blue', fontweight='bold', 
         bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))

# Thread 2 -> Account 2 (HOLDS)
arrow3 = FancyArrowPatch((8.5, 6), (8.5, 3.5), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='green')
ax1.add_patch(arrow3)
ax1.text(9.7, 4.75, '✓ HOLDS', fontsize=9, color='green', fontweight='bold', rotation=90)

# Thread 2 -> Account 1 (WAITS)
arrow4 = FancyArrowPatch((7.5, 6.5), (2.5, 3), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, 
                        color='green', linestyle='dashed')
ax1.add_patch(arrow4)
ax1.text(5.5, 5.2, 'WAITS FOR', fontsize=9, color='green', fontweight='bold',
         bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))

# Deadlock symbol
ax1.text(5, 0.8, '💀 CIRCULAR WAIT = DEADLOCK!', ha='center', fontsize=12, 
         color='red', fontweight='bold',
         bbox=dict(boxstyle='round', facecolor='yellow', alpha=0.7, edgecolor='red', linewidth=2))

# ============= RIGHT DIAGRAM: SOLUTION =============
ax2.set_xlim(0, 10)
ax2.set_ylim(0, 10)
ax2.axis('off')
ax2.set_title('Version 2: Fixed Lock Ordering\n(No Circular Wait)', fontsize=14, fontweight='bold', color='green')

# Thread 1
thread1_box2 = FancyBboxPatch((0.5, 6), 2, 1.5, boxstyle="round,pad=0.1", 
                              edgecolor='blue', facecolor='lightblue', linewidth=2)
ax2.add_patch(thread1_box2)
ax2.text(1.5, 6.75, 'Thread-1', ha='center', va='center', fontsize=11, fontweight='bold')

# Thread 2
thread2_box2 = FancyBboxPatch((7.5, 6), 2, 1.5, boxstyle="round,pad=0.1", 
                              edgecolor='green', facecolor='lightgreen', linewidth=2)
ax2.add_patch(thread2_box2)
ax2.text(8.5, 6.75, 'Thread-2', ha='center', va='center', fontsize=11, fontweight='bold')

# Account 1 (lower ID - locked FIRST)
acc1_box2 = FancyBboxPatch((0.5, 2), 2, 1.5, boxstyle="round,pad=0.1", 
                           edgecolor='purple', facecolor='lightyellow', linewidth=3)
ax2.add_patch(acc1_box2)
ax2.text(1.5, 2.75, 'Account\n6004', ha='center', va='center', fontsize=10, fontweight='bold')
ax2.text(1.5, 1.3, '🔒 Lock #1', ha='center', fontsize=9, color='purple', fontweight='bold')

# Account 2 (higher ID - locked SECOND)
acc2_box2 = FancyBboxPatch((7.5, 2), 2, 1.5, boxstyle="round,pad=0.1", 
                           edgecolor='purple', facecolor='lightyellow', linewidth=3)
ax2.add_patch(acc2_box2)
ax2.text(8.5, 2.75, 'Account\n6005', ha='center', va='center', fontsize=10, fontweight='bold')
ax2.text(8.5, 1.3, '🔒 Lock #2', ha='center', fontsize=9, color='purple', fontweight='bold')

# Both threads follow SAME order
# Thread 1 arrows
arrow5 = FancyArrowPatch((1.5, 6), (1.5, 3.5), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='blue')
ax2.add_patch(arrow5)
ax2.text(0.2, 4.75, '① First', fontsize=9, color='blue', fontweight='bold', rotation=90)

arrow6 = FancyArrowPatch((2.5, 6.2), (7.5, 3.2), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='blue')
ax2.add_patch(arrow6)
ax2.text(4.5, 5, '② Then', fontsize=9, color='blue', fontweight='bold',
         bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))

# Thread 2 arrows (SAME ORDER!)
arrow7 = FancyArrowPatch((7.5, 6.5), (2.5, 3), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='green')
ax2.add_patch(arrow7)
ax2.text(5.5, 5.4, '① First', fontsize=9, color='green', fontweight='bold',
         bbox=dict(boxstyle='round', facecolor='white', alpha=0.8))

arrow8 = FancyArrowPatch((8.5, 6), (8.5, 3.5), 
                        arrowstyle='->', mutation_scale=20, linewidth=2.5, color='green')
ax2.add_patch(arrow8)
ax2.text(9.8, 4.75, '② Then', fontsize=9, color='green', fontweight='bold', rotation=90)

# Success symbol
ax2.text(5, 0.8, '✓ NO CIRCULAR WAIT = NO DEADLOCK!', ha='center', fontsize=12, 
         color='darkgreen', fontweight='bold',
         bbox=dict(boxstyle='round', facecolor='lightgreen', alpha=0.7, edgecolor='green', linewidth=2))

plt.tight_layout()
plt.savefig('deadlock_diagram.png', dpi=300, bbox_inches='tight', facecolor='white')
print("✓ Diagram created: deadlock_diagram.png")
