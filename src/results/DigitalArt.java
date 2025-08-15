package results;

import hsa2.GraphicsConsole;
import java.awt.Color;
import java.awt.Font;

public class DigitalArt {
	public static void main(String[] args) {
		new DigitalArt();
	}

	GraphicsConsole gc = new GraphicsConsole(565, 400, "Tokyo Night, by Caden");

	DigitalArt() {
		// setup
		gc.setBackground(new Color(68, 112, 89, 255));
		gc.setAntiAlias(true);
		
		// drawing
		drawingPart1();
		drawingPart2();

		// text
		gc.setColor(Color.WHITE);
		gc.setFont(new Font("Courier New", Font.PLAIN, 18));
		gc.drawString("Tokyo Night", 13, 250);
		gc.setFont(new Font("Times New Roman", Font.ITALIC, 12));
		gc.drawString("by Caden Z.", 13, 270);
	}

	private void drawingPart1() {
		gc.setColor(new Color(68, 112, 89, 255));
		gc.fillPolygon(
		  new int[] {197, 198, 212, 239, 314, 335}, 
		  new int[] {-6, 53, 65, 117, 73, -7}, 
		  6);
		gc.setColor(new Color(91, 131, 96, 255));
		gc.fillPolygon(
		  new int[] {344, 337, 332, 326, 322, 319, 318, 319, 318, 317, 315, 314, 309, 307, 304, 303, 302, 302, 309, 320, 325, 327, 332, 340, 346, 357, 395, 390, 322}, 
		  new int[] {-4, -2, 0, 2, 8, 19, 25, 33, 45, 49, 54, 59, 72, 75, 77, 79, 82, 85, 87, 87, 87, 90, 92, 96, 95, 93, 37, -17, -36}, 
		  29);
		gc.setColor(new Color(102, 141, 114, 255));
		gc.fillPolygon(
		  new int[] {251, 252, 264, 271, 279, 284, 288, 298, 307, 316, 325, 336, 343, 344, 345, 353, 351, 349, 349, 348, 346, 339, 335, 333, 333}, 
		  new int[] {106, 102, 93, 90, 88, 85, 85, 86, 89, 88, 86, 90, 94, 99, 107, 115, 119, 124, 128, 133, 140, 148, 151, 156, 163}, 
		  25);
		gc.setColor(new Color(109, 141, 104, 255));
		gc.fillPolygon(
		  new int[] {251, 256, 261, 268, 273, 272, 276, 283, 291, 297, 301, 309, 320, 324, 325, 320, 318, 316, 315, 312, 311, 308, 301, 292, 288, 278, 269, 251, 245, 233, 226, 218, 217, 220, 229, 237, 245, 253, 258, 251, 254}, 
		  new int[] {111, 110, 110, 111, 112, 120, 125, 128, 131, 137, 142, 149, 154, 159, 169, 177, 183, 189, 198, 208, 208, 210, 214, 216, 217, 219, 220, 218, 217, 214, 210, 207, 193, 184, 175, 171, 168, 165, 156, 121, 104}, 
		  41);
		gc.setColor(new Color(79, 101, 133, 100));
		gc.fillPolygon(
		  new int[] {346, 338, 331, 326, 323, 320, 318, 317, 316, 315, 312, 310, 308, 308, 310, 315, 319, 325, 330, 328, 328, 332, 336, 343, 351}, 
		  new int[] {-12, -10, -7, -3, 2, 7, 11, 15, 18, 22, 28, 33, 40, 45, 45, 45, 43, 41, 38, 32, 22, 16, 11, 4, 0}, 
		  25);
		gc.setColor(new Color(79, 101, 133, 100));
		gc.fillPolygon(
		  new int[] {273, 263, 253, 242, 233, 231, 230, 232, 244, 254, 267, 276, 284}, 
		  new int[] {44, 46, 49, 53, 59, 64, 72, 77, 75, 70, 67, 61, 54}, 
		  13);
		gc.setColor(new Color(79, 101, 133, 100));
		gc.fillPolygon(
		  new int[] {324, 314, 303, 293, 285, 270, 258, 255, 281, 298, 318, 324}, 
		  new int[] {82, 81, 82, 82, 84, 88, 95, 101, 99, 98, 96, 94}, 
		  12);
		gc.setColor(new Color(105, 118, 143, 100));
		gc.fillPolygon(
		  new int[] {324, 312, 302, 293, 280, 270, 260, 253, 266, 291, 300, 321, 334}, 
		  new int[] {140, 139, 137, 131, 134, 143, 155, 166, 170, 164, 160, 157, 158}, 
		  13);

		/* *********************************************
		 * p10_background.csv
		 * *********************************************/

		gc.setColor(new Color(3, 3, 3, 255));
		gc.fillPolygon(
		  new int[] {-6, 116, 126, 134, 138, 145, 152, 153, 162, 160, 155, 162, 153, 157, 147, 92, 29, -46}, 
		  new int[] {287, 265, 274, 269, 267, 271, 281, 299, 313, 335, 352, 375, 386, 405, 408, 411, 414, 359}, 
		  18);
		gc.setColor(new Color(1, 54, 70, 255));
		gc.fillPolygon(
		  new int[] {143, 164, 180, 200, 211, 220, 230, 229, 221, 211, 202, 204, 192, 188, 198, 188, 170, 150, 145, 136, 140, 144, 130, 132}, 
		  new int[] {267, 260, 253, 250, 256, 270, 291, 311, 326, 313, 320, 330, 338, 357, 377, 394, 401, 405, 400, 383, 356, 336, 307, 292}, 
		  24);
		gc.setColor(new Color(0, 78, 49, 150));
		gc.fillPolygon(
		  new int[] {159, 146, 130, 125, 118, 113, 135, 150, 150, 150, 163, 169}, 
		  new int[] {406, 409, 391, 342, 330, 296, 282, 287, 305, 337, 359, 379}, 
		  12);
		gc.setColor(new Color(27, 75, 75, 255));
		gc.fillPolygon(
		  new int[] {570, 547, 532, 529, 536, 543, 541, 523, 520, 516, 526, 539, 559, 577, 593}, 
		  new int[] {252, 253, 261, 277, 290, 300, 307, 311, 311, 319, 326, 331, 330, 323, 291}, 
		  15);
		gc.setColor(new Color(26, 22, 19, 255));
		gc.fillPolygon(
		  new int[] {566, 551, 541, 525, 541, 563, 566, 572}, 
		  new int[] {328, 329, 336, 345, 347, 342, 338, 331}, 
		  8);
		gc.setColor(new Color(81, 102, 105, 255));
		gc.fillPolygon(
		  new int[] {566, 559, 542, 529, 526, 523, 526, 535, 545, 550, 561, 578}, 
		  new int[] {342, 343, 345, 348, 356, 362, 367, 374, 379, 381, 387, 368}, 
		  12);
		gc.setColor(new Color(39, 66, 61, 255));
		gc.fillPolygon(
		  new int[] {523, 527, 528, 529, 523, 513, 503, 496, 490, 489, 489, 520, 552, 567, 564, 544, 528}, 
		  new int[] {365, 358, 351, 348, 347, 349, 352, 359, 369, 380, 392, 404, 407, 395, 382, 374, 363}, 
		  17);
		gc.setColor(new Color(28, 56, 60, 255));
		gc.fillPolygon(
		  new int[] {544, 539, 530, 524, 531, 536, 539, 535, 527, 519, 512, 502, 495, 492, 491, 490, 489, 495, 501, 507, 516, 529, 537, 543, 545, 539}, 
		  new int[] {330, 329, 327, 323, 317, 313, 311, 307, 305, 303, 308, 313, 320, 330, 339, 354, 362, 364, 357, 353, 351, 350, 346, 338, 330, 326}, 
		  26);
		gc.setColor(new Color(18, 39, 44, 255));
		gc.fillPolygon(
		  new int[] {562, 554, 548, 549, 546, 542, 540, 535, 536, 563, 574, 582, 582}, 
		  new int[] {214, 214, 220, 229, 239, 242, 246, 255, 261, 259, 256, 249, 238}, 
		  13);
		gc.setColor(new Color(13, 12, 18, 255));
		gc.fillPolygon(
		  new int[] {557, 547, 536, 528, 523, 527, 539, 546, 552, 557, 560, 559}, 
		  new int[] {197, 200, 208, 225, 240, 251, 249, 239, 230, 215, 204, 201}, 
		  12);
		gc.setColor(new Color(15, 18, 23, 255));
		gc.fillPolygon(
		  new int[] {528, 527, 515, 509, 517, 529, 540, 536, 531}, 
		  new int[] {246, 243, 255, 266, 275, 273, 265, 250, 245}, 
		  9);
		gc.setColor(new Color(0, 16, 30, 255));
		gc.fillPolygon(
		  new int[] {512, 503, 497, 503, 514, 527, 526, 516}, 
		  new int[] {209, 218, 234, 245, 254, 245, 226, 217}, 
		  8);
		gc.setColor(new Color(31, 62, 64, 255));
		gc.fillPolygon(
		  new int[] {545, 534, 522, 522, 530, 539, 545}, 
		  new int[] {302, 297, 290, 272, 273, 283, 294}, 
		  7);
		gc.setColor(new Color(24, 59, 52, 255));
		gc.fillPolygon(
		  new int[] {533, 519, 513, 531, 547, 546, 532}, 
		  new int[] {293, 292, 303, 316, 311, 302, 296}, 
		  7);
		gc.setColor(new Color(24, 59, 52, 255));
		gc.fillPolygon(
		  new int[] {541, 527, 515, 532, 546, 540}, 
		  new int[] {295, 286, 292, 308, 303, 290}, 
		  6);
		gc.setColor(new Color(56, 56, 54, 255));
		gc.fillPolygon(
		  new int[] {525, 514, 504, 499, 499, 498, 498, 509, 520, 524, 519}, 
		  new int[] {271, 266, 267, 276, 286, 296, 306, 309, 303, 282, 269}, 
		  11);
		gc.setColor(new Color(0, 9, 0, 255));
		gc.fillPolygon(
		  new int[] {490, 489, 486, 482, 481, 478, 470, 478, 496, 503, 498, 495, 493}, 
		  new int[] {348, 353, 361, 369, 377, 382, 395, 400, 403, 397, 387, 369, 358}, 
		  13);
		gc.setColor(new Color(14, 31, 38, 255));
		gc.fillPolygon(
		  new int[] {506, 506, 507, 510, 504, 492, 481, 479, 477, 475, 481, 487, 494, 501}, 
		  new int[] {275, 283, 293, 306, 321, 339, 340, 318, 304, 289, 273, 271, 273, 276}, 
		  14);
		gc.setColor(new Color(15, 25, 27, 255));
		gc.fillPolygon(
		  new int[] {510, 504, 498, 489, 498, 511, 516, 508}, 
		  new int[] {247, 243, 249, 264, 278, 270, 254, 247}, 
		  8);
		gc.setColor(new Color(16, 40, 50, 255));
		gc.fillPolygon(
		  new int[] {500, 495, 486, 475, 467, 459, 453, 448, 446, 447, 454, 470, 488}, 
		  new int[] {235, 242, 247, 247, 248, 248, 248, 250, 257, 266, 274, 281, 282}, 
		  13);
		gc.setColor(new Color(0, 0, 2, 255));
		gc.fillPolygon(
		  new int[] {466, 452, 434, 422, 434, 456, 472, 487, 473}, 
		  new int[] {254, 251, 254, 262, 275, 282, 290, 293, 267}, 
		  9);
		gc.setColor(new Color(22, 66, 67, 255));
		gc.fillPolygon(
		  new int[] {485, 472, 457, 437, 419, 400, 377, 366, 391, 414, 464, 485, 484, 462}, 
		  new int[] {304, 283, 277, 274, 273, 271, 285, 317, 349, 389, 404, 378, 332, 281}, 
		  14);
		gc.setColor(new Color(32, 91, 89, 255));
		gc.fillPolygon(
		  new int[] {380, 365, 352, 366, 402, 430, 417, 394, 373}, 
		  new int[] {315, 324, 346, 368, 394, 392, 350, 320, 306}, 
		  9);
		gc.setColor(new Color(22, 115, 97, 255));
		gc.fillPolygon(
		  new int[] {419, 406, 383, 366, 353, 330, 324, 342, 358, 377, 398, 421}, 
		  new int[] {270, 266, 256, 245, 239, 239, 278, 306, 327, 305, 276, 272}, 
		  12);
		gc.setColor(new Color(69, 131, 118, 255));
		gc.fillPolygon(
		  new int[] {314, 289, 275, 288, 321, 344, 334, 314}, 
		  new int[] {240, 232, 240, 277, 300, 290, 253, 240}, 
		  8);
		gc.setColor(new Color(76, 139, 130, 255));
		gc.fillPolygon(
		  new int[] {276, 267, 262, 272, 292, 293, 278}, 
		  new int[] {244, 245, 265, 290, 297, 268, 245}, 
		  7);
		gc.setColor(new Color(98, 151, 99, 255));
		gc.fillPolygon(
		  new int[] {239, 225, 209, 218, 237, 254, 242}, 
		  new int[] {226, 232, 252, 279, 287, 253, 232}, 
		  7);
		gc.setColor(new Color(117, 143, 104, 255));
		gc.fillPolygon(
		  new int[] {264, 255, 235, 230, 264, 269, 262}, 
		  new int[] {240, 248, 273, 295, 299, 274, 250}, 
		  7);
		gc.setColor(new Color(23, 48, 45, 255));
		gc.fillPolygon(
		  new int[] {239, 231, 213, 204, 200, 196, 196, 198, 206, 231}, 
		  new int[] {301, 315, 311, 314, 337, 342, 348, 361, 375, 368}, 
		  10);
		gc.setColor(new Color(86, 109, 80, 255));
		gc.fillPolygon(
		  new int[] {200, 191, 187, 206, 206}, 
		  new int[] {336, 330, 357, 384, 344}, 
		  5);
		gc.setColor(new Color(119, 112, 94, 255));
		gc.fillPolygon(
		  new int[] {233, 218, 196, 175, 194, 242, 265, 237}, 
		  new int[] {356, 361, 375, 398, 408, 411, 390, 358}, 
		  8);
		gc.setColor(new Color(63, 88, 59, 255));
		gc.fillPolygon(
		  new int[] {400, 380, 352, 328, 349, 405, 412, 375}, 
		  new int[] {384, 366, 349, 371, 407, 407, 390, 372}, 
		  8);
		gc.setColor(new Color(25, 37, 23, 255));
		gc.fillPolygon(
		  new int[] {448, 415, 392, 429, 466, 432}, 
		  new int[] {391, 383, 394, 415, 401, 386}, 
		  6);
		gc.setColor(new Color(67, 82, 61, 255));
		gc.fillPolygon(
		  new int[] {342, 338, 325, 308, 295, 262, 259, 270, 320, 345, 335}, 
		  new int[] {385, 373, 372, 376, 386, 385, 392, 407, 418, 395, 377}, 
		  11);
		gc.setColor(new Color(70, 118, 92, 255));
		gc.fillPolygon(
		  new int[] {343, 328, 302, 266, 298, 330, 336}, 
		  new int[] {353, 347, 344, 371, 369, 373, 350}, 
		  7);
		gc.setColor(new Color(91, 115, 83, 255));
		gc.fillPolygon(
		  new int[] {319, 298, 272, 256, 270, 321, 313}, 
		  new int[] {368, 361, 364, 377, 388, 379, 369}, 
		  7);
		gc.setColor(new Color(91, 115, 83, 255));
		gc.fillPolygon(
		  new int[] {273, 257, 253, 273, 279}, 
		  new int[] {387, 374, 388, 414, 378}, 
		  5);
		gc.setColor(new Color(72, 116, 89, 255));
		gc.fillPolygon(
		  new int[] {298, 274, 243, 233, 245, 291, 301}, 
		  new int[] {340, 333, 336, 351, 368, 367, 339}, 
		  7);
		gc.setColor(new Color(87, 112, 72, 255));
		gc.fillPolygon(
		  new int[] {354, 339, 310, 315, 356, 365}, 
		  new int[] {312, 314, 331, 354, 356, 314}, 
		  6);
		gc.setColor(new Color(113, 150, 119, 255));
		gc.fillPolygon(
		  new int[] {323, 303, 283, 259, 248, 300, 337}, 
		  new int[] {289, 284, 288, 290, 303, 312, 297}, 
		  7);
		gc.setColor(new Color(98, 141, 114, 255));
		gc.fillPolygon(
		  new int[] {326, 313, 294, 264, 236, 226, 240, 273, 312, 334}, 
		  new int[] {304, 304, 304, 297, 299, 328, 346, 338, 345, 308}, 
		  10);
		gc.setColor(new Color(17, 27, 19, 255));
		gc.fillPolygon(
		  new int[] {483, 495, 499, 496, 480, 469, 481}, 
		  new int[] {372, 364, 350, 334, 331, 361, 370}, 
		  7);
		gc.setColor(new Color(186, 174, 126, 255));
		gc.fillPolygon(
		  new int[] {481, 463, 455, 463, 480, 480, 470}, 
		  new int[] {281, 282, 289, 314, 328, 296, 284}, 
		  7);
		gc.setColor(new Color(18, 18, 10, 255));
		gc.fillPolygon(
		  new int[] {554, 539, 533, 560}, 
		  new int[] {325, 328, 341, 328}, 
		  4);
		gc.setColor(new Color(35, 63, 64, 255));
		gc.fillPolygon(
		  new int[] {533, 519, 519, 528}, 
		  new int[] {355, 358, 374, 353}, 
		  4);
		gc.setColor(new Color(38, 82, 83, 255));
		gc.fillPolygon(
		  new int[] {525, 503, 506, 530}, 
		  new int[] {300, 307, 319, 308}, 
		  4);
		gc.setColor(new Color(21, 47, 60, 255));
		gc.fillPolygon(
		  new int[] {544, 538, 533, 539, 549, 547}, 
		  new int[] {246, 246, 256, 260, 251, 244}, 
		  6);
		gc.setColor(new Color(9, 17, 20, 255));
		gc.fillPolygon(
		  new int[] {523, 515, 510, 528}, 
		  new int[] {249, 248, 258, 251}, 
		  4);
		gc.setColor(new Color(5, 25, 34, 255));
		gc.fillPolygon(
		  new int[] {498, 490, 484, 502, 491}, 
		  new int[] {269, 264, 281, 276, 265}, 
		  5);
		gc.setColor(new Color(18, 28, 37, 255));
		gc.fillPolygon(
		  new int[] {509, 503, 488, 489, 511}, 
		  new int[] {236, 234, 244, 260, 241}, 
		  5);
		gc.setColor(new Color(80, 74, 52, 255));
		gc.fillPolygon(
		  new int[] {437, 425, 407, 433, 421}, 
		  new int[] {263, 265, 278, 273, 260}, 
		  5);
		gc.setColor(new Color(15, 19, 22, 255));
		gc.fillPolygon(
		  new int[] {446, 430, 428, 443}, 
		  new int[] {271, 270, 283, 271}, 
		  4);
		gc.setColor(new Color(157, 146, 28, 255));
		gc.fillPolygon(
		  new int[] {373, 367, 360, 375, 376}, 
		  new int[] {316, 315, 326, 326, 313}, 
		  5);
		gc.setColor(new Color(24, 84, 59, 255));
		gc.fillPolygon(
		  new int[] {346, 339, 333, 350, 349, 341}, 
		  new int[] {351, 350, 364, 358, 356, 351}, 
		  6);
		gc.setColor(new Color(102, 97, 77, 255));
		gc.fillPolygon(
		  new int[] {302, 300, 282, 296, 313}, 
		  new int[] {382, 378, 389, 393, 382}, 
		  5);
		gc.setColor(new Color(121, 132, 124, 255));
		gc.fillPolygon(
		  new int[] {332, 312, 318, 337}, 
		  new int[] {369, 363, 382, 369}, 
		  4);
		gc.setColor(new Color(53, 95, 83, 255));
		gc.fillPolygon(
		  new int[] {340, 330, 326, 346, 342}, 
		  new int[] {350, 352, 369, 373, 352}, 
		  5);
		gc.setColor(new Color(75, 91, 80, 255));
		gc.fillPolygon(
		  new int[] {276, 258, 237, 245, 286, 260}, 
		  new int[] {361, 357, 356, 379, 370, 357}, 
		  6);
		gc.setColor(new Color(86, 123, 92, 255));
		gc.fillPolygon(
		  new int[] {243, 233, 219, 239, 259, 235}, 
		  new int[] {340, 338, 352, 365, 348, 329}, 
		  6);
		gc.setColor(new Color(0, 5, 25, 255));
		gc.fillPolygon(
		  new int[] {204, 195, 184, 191, 213, 203}, 
		  new int[] {363, 351, 356, 381, 374, 348}, 
		  6);
		gc.setColor(new Color(61, 31, 65, 255));
		gc.fillPolygon(
		  new int[] {207, 208, 195, 195, 215, 208}, 
		  new int[] {329, 316, 324, 342, 327, 314}, 
		  6);
		gc.setColor(new Color(105, 153, 131, 255));
		gc.fillPolygon(
		  new int[] {238, 230, 216, 221, 219, 236, 248, 252, 237}, 
		  new int[] {290, 281, 279, 297, 316, 320, 309, 292, 287}, 
		  9);
		gc.setColor(new Color(106, 131, 99, 255));
		gc.fillPolygon(
		  new int[] {273, 265, 255, 272, 269}, 
		  new int[] {282, 279, 295, 294, 283}, 
		  5);
		gc.setColor(new Color(83, 150, 132, 255));
		gc.fillPolygon(
		  new int[] {309, 302, 286, 297, 306}, 
		  new int[] {281, 278, 283, 295, 282}, 
		  5);
		gc.setColor(new Color(10, 36, 33, 255));
		gc.fillPolygon(
		  new int[] {343, 331, 321, 312, 323, 321, 342, 345, 337}, 
		  new int[] {293, 291, 301, 306, 313, 327, 318, 304, 296}, 
		  9);
		gc.setColor(new Color(0, 23, 11, 255));
		gc.fillPolygon(
		  new int[] {354, 345, 334, 352, 353}, 
		  new int[] {306, 301, 315, 320, 304}, 
		  5);
		gc.setColor(new Color(79, 131, 109, 255));
		gc.fillPolygon(
		  new int[] {318, 305, 290, 316, 319}, 
		  new int[] {342, 335, 348, 356, 342}, 
		  5);
		gc.setColor(new Color(83, 115, 65, 255));
		gc.fillPolygon(
		  new int[] {265, 249, 259, 268}, 
		  new int[] {369, 372, 386, 371}, 
		  4);
		gc.setColor(new Color(56, 67, 61, 255));
		gc.fillPolygon(
		  new int[] {294, 280, 285, 297}, 
		  new int[] {381, 381, 392, 382}, 
		  4);
		gc.setColor(new Color(0, 25, 69, 255));
		gc.fillPolygon(
		  new int[] {370, 361, 350, 379}, 
		  new int[] {324, 324, 340, 329}, 
		  4);
		gc.setColor(new Color(107, 134, 101, 255));
		gc.fillPolygon(
		  new int[] {276, 272, 265, 261, 278, 281}, 
		  new int[] {284, 279, 274, 284, 302, 283}, 
		  6);
		gc.setColor(new Color(65, 96, 98, 255));
		gc.fillPolygon(
		  new int[] {534, 522, 519, 533}, 
		  new int[] {364, 358, 372, 364}, 
		  4);
		gc.setColor(new Color(108, 164, 135, 255));
		gc.fillPolygon(
		  new int[] {266, 247, 238, 238, 272, 283, 263}, 
		  new int[] {198, 202, 221, 255, 259, 228, 197}, 
		  7);
		gc.setColor(new Color(112, 145, 116, 255));
		gc.fillPolygon(
		  new int[] {304, 281, 267, 284, 326, 326, 296}, 
		  new int[] {207, 202, 218, 246, 249, 231, 208}, 
		  7);
		gc.setColor(new Color(121, 137, 134, 255));
		gc.fillPolygon(
		  new int[] {357, 359, 341, 326, 305, 324, 326}, 
		  new int[] {246, 237, 221, 205, 213, 246, 265}, 
		  7);
		gc.setColor(new Color(139, 169, 97, 255));
		gc.fillPolygon(
		  new int[] {255, 249, 224, 204, 202, 234, 254}, 
		  new int[] {200, 196, 206, 230, 254, 238, 208}, 
		  7);
		gc.setColor(new Color(91, 145, 131, 255));
		gc.fillPolygon(
		  new int[] {363, 358, 334, 323, 346, 381, 365, 346}, 
		  new int[] {220, 209, 197, 201, 233, 253, 216, 203}, 
		  8);
		gc.setColor(new Color(114, 159, 130, 255));
		gc.fillPolygon(
		  new int[] {261, 244, 221, 223, 272, 279, 260}, 
		  new int[] {174, 181, 196, 210, 210, 192, 180}, 
		  7);
		gc.setColor(new Color(119, 153, 128, 255));
		gc.fillPolygon(
		  new int[] {288, 283, 274, 267, 290, 312, 338, 344, 319, 306}, 
		  new int[] {177, 179, 197, 210, 213, 214, 211, 195, 185, 169}, 
		  10);
		gc.setColor(new Color(94, 139, 110, 255));
		gc.fillPolygon(
		  new int[] {280, 266, 252, 277, 299, 288}, 
		  new int[] {162, 163, 180, 194, 171, 155}, 
		  6);
		gc.setColor(new Color(117, 147, 111, 255));
		gc.fillPolygon(
		  new int[] {223, 203, 181, 180, 195, 221, 231}, 
		  new int[] {194, 203, 221, 244, 257, 238, 212}, 
		  7);
		gc.setColor(new Color(16, 64, 86, 255));
		gc.fillPolygon(
		  new int[] {189, 178, 154, 116, 101, 171, 187, 182}, 
		  new int[] {225, 228, 239, 259, 277, 271, 241, 229}, 
		  8);
		gc.setColor(new Color(2, 2, 4, 255));
		gc.fillPolygon(
		  new int[] {125, 99, 43, 23, 127, 131, 101}, 
		  new int[] {252, 258, 270, 290, 289, 255, 249}, 
		  7);
		gc.setColor(new Color(16, 57, 75, 255));
		gc.fillPolygon(
		  new int[] {130, 104, 77, 70, 146, 157}, 
		  new int[] {253, 252, 258, 287, 284, 262}, 
		  6);
		gc.setColor(new Color(7, 53, 40, 255));
		gc.fillPolygon(
		  new int[] {134, 106, 65, 19, 90, 119, 148}, 
		  new int[] {280, 276, 293, 313, 329, 343, 294}, 
		  7);
		gc.setColor(new Color(7, 7, 7, 255));
		gc.fillPolygon(
		  new int[] {127, 111, 74, 124, 170, 110}, 
		  new int[] {339, 331, 365, 386, 350, 328}, 
		  6);
		gc.setColor(new Color(0, 24, 0, 255));
		gc.fillPolygon(
		  new int[] {142, 104, 95, 125, 179}, 
		  new int[] {329, 326, 356, 379, 356}, 
		  5);
		gc.setColor(new Color(21, 71, 82, 255));
		gc.fillPolygon(
		  new int[] {360, 383, 398, 445, 461, 438, 385, 364, 360}, 
		  new int[] {221, 232, 243, 250, 271, 289, 273, 232, 216}, 
		  9);
		gc.setColor(new Color(18, 35, 53, 255));
		gc.fillPolygon(
		  new int[] {380, 353, 344, 374, 404, 386}, 
		  new int[] {213, 199, 217, 249, 237, 214}, 
		  6);
		gc.setColor(new Color(13, 46, 63, 255));
		gc.fillPolygon(
		  new int[] {478, 448, 413, 407, 473, 467, 438}, 
		  new int[] {237, 231, 235, 259, 261, 236, 234}, 
		  7);
		gc.setColor(new Color(27, 105, 105, 255));
		gc.fillPolygon(
		  new int[] {229, 204, 172, 205, 241, 235}, 
		  new int[] {220, 219, 238, 264, 242, 220}, 
		  6);
		gc.setColor(new Color(30, 102, 80, 255));
		gc.fillPolygon(
		  new int[] {224, 201, 194, 229, 233}, 
		  new int[] {211, 213, 237, 223, 211}, 
		  5);
		gc.setColor(new Color(127, 48, 17, 255));
		gc.fillPolygon(
		  new int[] {12, -6, -10, 22, 17}, 
		  new int[] {384, 380, 405, 405, 383}, 
		  5);

		/* *********************************************
		 * p11_streetFloorColor.csv
		 * *********************************************/

		gc.setColor(new Color(10, 27, 45, 255));
		gc.fillPolygon(
		  new int[] {202, 205, 211, 218, 222, 223, 224, 226, 227, 232, 237, 241, 241, 245, 254, 255, 258, 258, 262, 262, 255, 253, 250, 245, 243, 240, 239, 237, 237, 234, 230, 226, 222, 219, 214, 213, 207, 182, 164, 152, -4, -13, 204}, 
		  new int[] {1, 47, 47, 56, 57, 59, 62, 67, 72, 84, 91, 91, 98, 100, 107, 124, 128, 135, 142, 156, 168, 179, 171, 172, 185, 183, 177, 181, 191, 187, 193, 190, 190, 182, 182, 190, 194, 205, 204, 200, 170, -15, -13}, 
		  43);
		gc.setColor(new Color(2, 32, 40, 255));
		gc.fillPolygon(
		  new int[] {367, 368, 365, 361, 359, 357, 356, 354, 348, 348, 350, 349, 347, 344, 345, 343, 343, 340, 340, 339, 338, 337, 337, 327, 321, 319, 319, 319, 317, 317, 309, 308, 333, 593, 590, 370}, 
		  new int[] {1, 40, 41, 39, 45, 45, 50, 50, 63, 69, 69, 76, 76, 48, 85, 99, 121, 117, 109, 110, 126, 128, 145, 155, 161, 159, 164, 171, 174, 178, 191, 194, 230, 221, -20, -16}, 
		  36);

		/* *********************************************
		 * p20_buildingsBackground.csv
		 * *********************************************/

		gc.setColor(new Color(9, 51, 63, 255));
		gc.fillPolygon(
		  new int[] {202, 195, 185, 187, 194, 204}, 
		  new int[] {14, 18, 31, 39, 40, 43}, 
		  6);
		gc.setColor(new Color(4, 25, 30, 255));
		gc.fillPolygon(
		  new int[] {135, 148, 161, 188, 183, 171, 160, 155, 146, 133}, 
		  new int[] {13, 15, 11, 10, 37, 36, 43, 41, 45, 28}, 
		  10);
		gc.setColor(new Color(0, 26, 36, 255));
		gc.fillPolygon(
		  new int[] {196, 204, 209, 219, 221, 215, 231, 232, 211, 208, 205, 180, 179}, 
		  new int[] {55, 56, 64, 67, 82, 89, 96, 101, 103, 92, 83, 86, 52}, 
		  13);
		gc.setColor(new Color(8, 40, 55, 255));
		gc.fillPolygon(
		  new int[] {193, 203, 203, 211, 215, 223, 222, 206, 187, 182}, 
		  new int[] {45, 47, 52, 49, 59, 62, 65, 61, 56, 45}, 
		  10);
		gc.setColor(new Color(4, 34, 42, 255));
		gc.fillPolygon(
		  new int[] {116, 125, 128, 130, 128, 127, 125, 125, 123, 119, 114}, 
		  new int[] {23, 10, 17, 24, 32, 21, 33, 30, 28, 34, 31}, 
		  11);
		gc.setColor(new Color(4, 34, 42, 255));
		gc.fillPolygon(
		  new int[] {84, 89, 98, 102, 99, 98, 93, 82}, 
		  new int[] {27, 19, 18, 22, 32, 38, 43, 35}, 
		  8);
		gc.setColor(new Color(4, 28, 32, 255));
		gc.fillPolygon(
		  new int[] {40, 49, 60, 60, 56, 52, 44}, 
		  new int[] {45, 33, 34, 42, 46, 55, 58}, 
		  7);
		gc.setColor(new Color(4, 28, 32, 255));
		gc.fillPolygon(
		  new int[] {14, 24, 33, 37, 36, 29, 23}, 
		  new int[] {70, 57, 59, 63, 77, 86, 77}, 
		  7);
		gc.setColor(new Color(0, 23, 27, 255));
		gc.fillPolygon(
		  new int[] {121, 117, 98, 83, 79, 62, 52, 40, 35, 37, 31, 22, 13, 10, -2, -18, 132}, 
		  new int[] {3, 17, 20, 24, 34, 36, 32, 36, 42, 51, 60, 59, 59, 68, 70, -9, -18}, 
		  17);
		gc.setColor(new Color(8, 13, 17, 255));
		gc.fillPolygon(
		  new int[] {63, 80, 89, 98, 101, 112, 115, 127, 108, 111, 110, 100, 84, 79, 71, 58, 44, 46, 40, 55}, 
		  new int[] {43, 35, 45, 44, 28, 23, 36, 35, 59, 86, 96, 85, 85, 99, 110, 116, 109, 85, 72, 59}, 
		  20);
		gc.setColor(new Color(8, 13, 17, 255));
		gc.fillPolygon(
		  new int[] {94, 97, 89, 95, 93, 95, 100, 104, 111, 124, 127, 107, 112}, 
		  new int[] {98, 108, 115, 126, 131, 153, 166, 172, 149, 144, 130, 122, 100}, 
		  13);
		gc.setColor(new Color(0, 25, 32, 255));
		gc.fillPolygon(
		  new int[] {-1, 16, 27, 39, 41, 25, 8}, 
		  new int[] {78, 83, 89, 91, 106, 101, 95}, 
		  7);
		gc.setColor(new Color(5, 35, 45, 255));
		gc.fillPolygon(
		  new int[] {137, 129, 122, 173, 172}, 
		  new int[] {119, 125, 151, 169, 140}, 
		  5);
		gc.setColor(new Color(0, 28, 40, 255));
		gc.fillPolygon(
		  new int[] {148, 168, 182, 173, 132, 140}, 
		  new int[] {70, 74, 115, 130, 110, 92}, 
		  6);
		gc.setColor(new Color(20, 70, 71, 255));
		gc.fillPolygon(
		  new int[] {125, 130, 134, 129}, 
		  new int[] {104, 103, 104, 109}, 
		  4);
		gc.setColor(new Color(49, 118, 115, 255));
		gc.fillPolygon(
		  new int[] {234, 240, 242, 248, 249, 253, 256, 259, 259, 240}, 
		  new int[] {98, 97, 102, 104, 111, 114, 130, 131, 140, 139}, 
		  10);
		gc.setColor(new Color(1, 53, 64, 255));
		gc.fillPolygon(
		  new int[] {234, 236, 241, 232, 233, 226, 222, 222, 218, 218, 216, 216, 211, 198, 196}, 
		  new int[] {108, 119, 144, 147, 139, 145, 150, 161, 161, 146, 147, 157, 149, 146, 108}, 
		  15);
		gc.setColor(new Color(56, 126, 115, 255));
		gc.fillPolygon(
		  new int[] {261, 255, 244, 235, 229, 224, 215, 217, 229, 236, 252, 261}, 
		  new int[] {141, 146, 144, 152, 152, 166, 167, 181, 187, 173, 169, 161}, 
		  12);
		gc.setColor(new Color(7, 38, 43, 255));
		gc.fillPolygon(
		  new int[] {227, 229, 231, 235, 236, 235, 230, 226, 217, 214, 209, 206, 206, 202, 200, 199, 197, 197, 195, 193, 190, 186, 181, 177, 177, 173, 174, 178, 180, 181, 171, 169, 173, 175, 177}, 
		  new int[] {96, 103, 107, 111, 115, 120, 121, 119, 118, 119, 121, 124, 124, 130, 133, 138, 143, 144, 147, 148, 148, 148, 147, 145, 145, 139, 133, 126, 119, 111, 104, 96, 86, 79, 76}, 
		  35);
		gc.setColor(new Color(49, 118, 115, 255));
		gc.fillPolygon(
		  new int[] {243, 242, 240, 239, 235, 234, 235, 232, 236, 241, 247, 252, 254, 258, 259, 263, 262, 258, 252, 244}, 
		  new int[] {139, 140, 142, 144, 150, 152, 154, 156, 155, 154, 152, 150, 152, 151, 150, 143, 140, 137, 140, 140}, 
		  20);
		gc.setColor(new Color(27, 111, 121, 255));
		gc.fillPolygon(
		  new int[] {229, 229, 229, 231, 233, 236, 237, 240, 243, 244, 242, 236, 233, 229, 227, 227, 227, 225, 223, 221, 221, 220, 219, 215, 213, 212, 212, 213, 214, 215, 215, 217, 217, 217, 222, 221}, 
		  new int[] {142, 147, 147, 149, 149, 146, 146, 144, 141, 148, 149, 154, 154, 154, 157, 160, 164, 167, 169, 169, 169, 169, 169, 169, 167, 163, 161, 160, 158, 156, 148, 147, 160, 162, 161, 151}, 
		  36);
		gc.setColor(new Color(27, 111, 121, 255));
		gc.fillPolygon(
		  new int[] {227, 233, 234, 234, 231, 233, 236, 238, 239, 240, 242, 242}, 
		  new int[] {143, 139, 139, 141, 146, 147, 147, 145, 142, 141, 140, 145}, 
		  12);
		gc.setColor(new Color(27, 111, 121, 255));
		gc.fillPolygon(
		  new int[] {231, 227, 227, 235, 236, 230}, 
		  new int[] {143, 144, 150, 151, 147, 143}, 
		  6);
		gc.setColor(new Color(1, 53, 64, 255));
		gc.fillPolygon(
		  new int[] {233, 239, 241, 245, 240, 238}, 
		  new int[] {120, 120, 138, 139, 142, 136}, 
		  6);
		gc.setColor(new Color(11, 67, 80, 255));
		gc.fillPolygon(
		  new int[] {244, 236, 233, 229, 220, 220, 220, 221, 223, 228, 232, 232, 236, 242, 243, 244}, 
		  new int[] {100, 101, 102, 101, 95, 89, 82, 74, 71, 72, 77, 82, 86, 89, 95, 98}, 
		  16);
		gc.setColor(new Color(3, 32, 40, 255));
		gc.fillPolygon(
		  new int[] {142, 141, 141, 141, 137, 132, 130, 121, 123, 130, 132, 131, 127, 126, 118, 111, 108, 112, 111, 105, 107, 111, 119, 121, 121, 122}, 
		  new int[] {126, 126, 118, 113, 110, 107, 106, 105, 103, 98, 96, 92, 90, 88, 85, 87, 93, 101, 107, 114, 122, 127, 127, 131, 140, 147}, 
		  26);
		gc.setColor(new Color(9, 24, 29, 255));
		gc.fillPolygon(
		  new int[] {84, 91, 93, 95, 94, 96, 98, 98, 96, 90, 81, 67, 58, 59, 69, 74, 78}, 
		  new int[] {88, 86, 88, 92, 101, 115, 124, 132, 137, 139, 137, 129, 122, 112, 106, 100, 89}, 
		  17);
		gc.setColor(new Color(2, 23, 28, 255));
		gc.fillPolygon(
		  new int[] {103, 111, 121, 129, 139, 142, 144, 138, 127, 116, 100, 98, 109}, 
		  new int[] {71, 67, 66, 66, 69, 76, 84, 90, 86, 85, 85, 75, 65}, 
		  13);
		gc.setColor(new Color(3, 21, 31, 255));
		gc.fillPolygon(
		  new int[] {109, 112, 125, 136, 142, 142, 134, 122, 108, 102}, 
		  new int[] {54, 48, 43, 44, 50, 55, 64, 74, 67, 58}, 
		  10);
		gc.setColor(new Color(5, 34, 42, 255));
		gc.fillPolygon(
		  new int[] {153, 171, 174, 179, 181, 181, 175, 159, 155, 150}, 
		  new int[] {48, 42, 42, 47, 56, 70, 82, 78, 65, 50}, 
		  10);
		gc.setColor(new Color(0, 16, 26, 255));
		gc.fillPolygon(
		  new int[] {88, 84, 82, 82, 79, 77, 75, 69, 65, 63, 60, 56, 54, 50, 46, 42, 38, 36, 34, 34, 35, 33, 30, 33, 40, 44, 44, 48, 54, 58, 64, 71, 77, 84}, 
		  new int[] {41, 41, 36, 28, 27, 29, 32, 32, 33, 37, 43, 51, 54, 59, 56, 52, 49, 51, 60, 65, 76, 81, 85, 90, 91, 89, 77, 67, 62, 56, 51, 47, 44, 45}, 
		  34);
		gc.setColor(new Color(0, 16, 26, 255));
		gc.fillPolygon(
		  new int[] {20, 18, 12, 11, 7, 4, 3, 9, 18, 24, 31, 26, 19, 15, 19, 21, 16}, 
		  new int[] {59, 57, 61, 65, 68, 72, 78, 81, 86, 88, 87, 82, 78, 72, 63, 58, 61}, 
		  17);
		gc.setColor(new Color(11, 36, 40, 255));
		gc.fillPolygon(
		  new int[] {117, 121, 133, 131, 145, 164, 173, 180, 183, 188, 196, 203, 206, 205, 201, 186, 168, 143, 132}, 
		  new int[] {1, 4, 17, 20, 17, 17, 13, 14, 19, 25, 23, 20, 14, 5, 1, -4, -2, -1, -4}, 
		  19);
		gc.setColor(new Color(1, 54, 58, 255));
		gc.fillPolygon(
		  new int[] {186, 186, 186, 186, 187, 187, 190, 198, 205, 211, 219, 219, 216, 215, 214, 215, 214, 209, 206, 202, 200}, 
		  new int[] {145, 148, 152, 157, 166, 171, 176, 178, 180, 183, 182, 180, 175, 168, 164, 160, 156, 152, 151, 149, 146}, 
		  21);

		/* *********************************************
		 * p31_buildingsDetailL.csv
		 * *********************************************/

		gc.setColor(new Color(8, 9, 14, 255));
		gc.fillPolygon(
		  new int[] {527, 478, 423, 424, 459, 457, 423, 425, 446, 449, 577, 587}, 
		  new int[] {0, 97, 116, 160, 143, 172, 187, 192, 193, 201, 196, 75}, 
		  12);
		gc.setColor(new Color(16, 68, 81, 255));
		gc.fillPolygon(
		  new int[] {540, 546, 592, 592}, 
		  new int[] {169, 125, 116, 171}, 
		  4);
		gc.setColor(new Color(6, 31, 36, 255));
		gc.fillPolygon(
		  new int[] {546, 567, 544, 517}, 
		  new int[] {109, 133, 179, 188}, 
		  4);
		gc.setColor(new Color(23, 72, 77, 255));
		gc.fillPolygon(
		  new int[] {426, 458, 457, 426}, 
		  new int[] {160, 144, 175, 189}, 
		  4);
		gc.setColor(new Color(23, 72, 77, 255));
		gc.fillPolygon(
		  new int[] {425, 383, 380, 424}, 
		  new int[] {188, 187, 159, 160}, 
		  4);
		gc.setColor(new Color(3, 28, 33, 255));
		gc.setStroke(2);
		gc.drawLine(425, 162, 427 ,192);
		gc.setColor(new Color(3, 28, 33, 255));
		gc.setStroke(2);
		gc.drawLine(455, 146, 455 ,180);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(1);
		gc.drawLine(426, 168, 460 ,151);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(1);
		gc.drawLine(428, 178, 459 ,163);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(1);
		gc.drawLine(425, 164, 457 ,146);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(1);
		gc.drawLine(424, 174, 458 ,157);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(1);
		gc.drawLine(426, 184, 455 ,172);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(2);
		gc.drawLine(395, 161, 397 ,190);
		gc.setColor(new Color(4, 47, 53, 255));
		gc.setStroke(2);
		gc.drawLine(409, 161, 413 ,191);
		gc.setColor(new Color(6, 16, 25, 255));
		gc.setStroke(1);
		gc.drawLine(426, 168, 411 ,169);
		gc.setColor(new Color(6, 16, 25, 255));
		gc.setStroke(1);
		gc.drawLine(397, 177, 410 ,176);
		gc.setColor(new Color(6, 16, 25, 255));
		gc.setStroke(1);
		gc.drawLine(398, 185, 384 ,185);
		gc.setColor(new Color(6, 16, 25, 255));
		gc.setStroke(1);
		gc.drawLine(395, 172, 381 ,173);
		gc.setColor(new Color(6, 16, 25, 255));
		gc.setStroke(1);
		gc.drawLine(409, 183, 423 ,182);
		gc.setColor(new Color(0, 13, 14, 255));
		gc.fillPolygon(
		  new int[] {425, 433, 440, 446, 445, 421, 424, 422}, 
		  new int[] {38, 61, 78, 99, 111, 118, 92, 64}, 
		  8);
		gc.setColor(new Color(7, 54, 64, 255));
		gc.fillPolygon(
		  new int[] {434, 447, 477, 490, 471, 464, 438, 420, 434}, 
		  new int[] {61, 101, 86, 59, 43, 5, 6, 32, 65}, 
		  9);
		gc.setColor(new Color(9, 42, 49, 255));
		gc.fillPolygon(
		  new int[] {461, 471, 488, 502, 519, 510, 502, 470}, 
		  new int[] {8, 49, 65, 66, 34, 17, 3, -3}, 
		  8);
		gc.setColor(new Color(21, 59, 68, 255));
		gc.fillPolygon(
		  new int[] {533, 534, 548, 550, 559, 564, 576, 577, 529}, 
		  new int[] {3, 11, 14, 24, 30, 39, 41, -5, -13}, 
		  9);
		gc.setColor(new Color(19, 48, 56, 255));
		gc.fillPolygon(
		  new int[] {497, 505, 513, 522, 525, 524, 498}, 
		  new int[] {2, 16, 24, 19, 6, -4, -5}, 
		  7);

		/* *********************************************
		 * p32_buildingsDetailR.csv
		 * *********************************************/

		gc.setColor(new Color(248, 129, 0, 255));
		gc.fillPolygon(
		  new int[] {138, 137, 139, 138, 140, 140, 141, 141, 143, 144, 146, 146, 145, 143, 142, 139}, 
		  new int[] {42, 48, 57, 66, 68, 68, 58, 59, 69, 72, 68, 58, 45, 45, 56, 43}, 
		  16);
		gc.setColor(new Color(248, 129, 0, 255));
		gc.fillOval(148, 48, 2 ,26);
		gc.setColor(new Color(248, 129, 0, 255));
		gc.fillOval(152, 50, 3 ,34);
		gc.setColor(new Color(234, 102, 63, 255));
		gc.fillOval(156, 59, 3 ,24);
		gc.setColor(new Color(234, 102, 63, 255));
		gc.fillOval(154, 95, 3 ,24);
		gc.setColor(new Color(255, 132, 54, 255));
		gc.fillOval(149, 90, 3 ,26);
		gc.setColor(new Color(252, 96, 35, 255));
		gc.fillOval(167, 111, 3 ,23);
		gc.setColor(new Color(180, 130, 69, 255));
		gc.setStroke(1);
		gc.drawLine(164, 107, 164 ,119);
		gc.setColor(new Color(217, 102, 45, 255));
		gc.fillOval(166, 73, 3 ,23);
		gc.setColor(new Color(233, 166, 150, 255));
		gc.setStroke(1);
		gc.drawLine(164, 122, 163 ,126);
		gc.setColor(new Color(255, 70, 68, 255));
		gc.fillOval(158, 126, 2 ,4);
		gc.setColor(new Color(212, 138, 53, 255));
		gc.setStroke(1);
		gc.drawLine(146, 100, 143 ,107);
		gc.setColor(new Color(212, 138, 53, 255));
		gc.setStroke(2);
		gc.drawLine(139, 102, 139 ,110);
		gc.setColor(new Color(204, 182, 143, 255));
		gc.setStroke(2);
		gc.drawLine(86, 59, 88 ,66);
		gc.setColor(new Color(255, 230, 158, 255));
		gc.setStroke(2);
		gc.drawLine(87, 49, 87 ,56);
		gc.setColor(new Color(255, 230, 158, 255));
		gc.setStroke(2);
		gc.drawLine(83, 48, 83 ,54);
		gc.setColor(new Color(255, 202, 86, 255));
		gc.setStroke(2);
		gc.drawLine(72, 39, 73 ,48);
		gc.setColor(new Color(255, 189, 81, 255));
		gc.setStroke(2);
		gc.drawLine(67, 34, 68 ,46);
		gc.setColor(new Color(175, 152, 100, 255));
		gc.setStroke(2);
		gc.drawLine(67, 48, 68 ,63);
		gc.setColor(new Color(224, 182, 76, 255));
		gc.setStroke(2);
		gc.drawLine(72, 51, 72 ,59);
		gc.setColor(new Color(230, 221, 162, 255));
		gc.fillRect(154, 153, 3 ,1);
		gc.setColor(new Color(207, 218, 88, 255));
		gc.fillRect(41, 156, 4 ,2);
		gc.setColor(new Color(207, 218, 88, 255));
		gc.fillRect(40, 160, 2 ,1);
		gc.setColor(new Color(237, 245, 168, 255));
		gc.fillRect(41, 162, 3 ,2);
		gc.setColor(new Color(242, 118, 129, 255));
		gc.fillRect(19, 156, 3 ,1);
		gc.setColor(new Color(183, 69, 32, 255));
		gc.fillRect(13, 153, 2 ,2);
		gc.setColor(new Color(255, 181, 132, 255));
		gc.fillRect(236, 122, 4 ,19);
		gc.setColor(new Color(204, 165, 26, 255));
		gc.fillPolygon(
		  new int[] {238, 245, 245, 243, 239, 239, 243, 243, 237}, 
		  new int[] {150, 149, 159, 163, 163, 169, 169, 170, 170}, 
		  9);

		/* *********************************************
		 * p41_buildingsForegroundL.csv
		 * *********************************************/

		gc.setColor(new Color(215, 145, 93, 255));
		gc.fillPolygon(
		  new int[] {430, 429, 433, 433}, 
		  new int[] {-1, 13, 10, 0}, 
		  4);
		gc.setColor(new Color(255, 201, 166, 255));
		gc.setStroke(1);
		gc.drawLine(436, 0, 436 ,4);
		gc.setColor(new Color(230, 155, 126, 255));
		gc.fillOval(417, 11, 5 ,24);
		gc.setColor(new Color(255, 238, 34, 255));
		gc.setStroke(2);
		gc.drawLine(431, 41, 431 ,62);
		gc.setColor(new Color(234, 255, 17, 255));
		gc.setStroke(1);
		gc.drawLine(434, 38, 434 ,50);
		gc.setColor(new Color(249, 198, 9, 255));
		gc.setStroke(2);
		gc.drawLine(439, 34, 439 ,52);
		gc.setColor(new Color(243, 160, 58, 255));
		gc.fillPolygon(
		  new int[] {488, 488, 491, 493, 495, 495}, 
		  new int[] {51, 54, 54, 55, 53, 51}, 
		  6);
		gc.setColor(new Color(239, 145, 32, 255));
		gc.fillPolygon(
		  new int[] {543, 551, 551, 544}, 
		  new int[] {105, 103, 133, 135}, 
		  4);
		gc.setColor(new Color(15, 0, 34, 255));
		gc.setStroke(1);
		gc.drawLine(551, 110, 542 ,112);
		gc.setColor(new Color(15, 0, 34, 255));
		gc.setStroke(1);
		gc.drawLine(551, 119, 542 ,124);
		gc.setColor(new Color(15, 0, 34, 255));
		gc.setStroke(1);
		gc.drawLine(547, 104, 547 ,135);
		gc.setColor(new Color(255, 227, 103, 255));
		gc.fillPolygon(
		  new int[] {520, 526, 526, 520}, 
		  new int[] {117, 113, 141, 143}, 
		  4);
		gc.setColor(new Color(0, 9, 0, 255));
		gc.setStroke(1);
		gc.drawLine(526, 128, 518 ,130);
		gc.setColor(new Color(0, 9, 0, 255));
		gc.setStroke(1);
		gc.drawLine(523, 113, 523 ,143);
		gc.setColor(new Color(250, 139, 60, 255));
		gc.fillRect(479, 134, 3 ,20);
		gc.setColor(new Color(0, 12, 19, 255));
		gc.setStroke(1);
		gc.drawLine(482, 143, 477 ,145);
		gc.setColor(new Color(255, 190, 131, 255));
		gc.fillRect(462, 138, 3 ,22);
		gc.setColor(new Color(17, 9, 0, 255));
		gc.setStroke(1);
		gc.drawLine(464, 145, 460 ,148);
		gc.setColor(new Color(241, 152, 58, 255));
		gc.fillRect(496, 137, 13 ,33);
		gc.setColor(new Color(241, 152, 58, 255));
		gc.fillRect(497, 136, 10 ,1);
		gc.setColor(new Color(243, 118, 60, 255));
		gc.fillPolygon(
		  new int[] {488, 509, 506, 507, 500, 500, 497, 497, 488}, 
		  new int[] {173, 172, 176, 182, 182, 182, 182, 181, 182}, 
		  9);
		gc.setColor(new Color(255, 150, 73, 255));
		gc.fillPolygon(
		  new int[] {487, 509, 509, 503, 500, 493, 488}, 
		  new int[] {185, 186, 186, 188, 188, 190, 188}, 
		  7);
		gc.setColor(new Color(211, 201, 88, 255));
		gc.fillPolygon(
		  new int[] {500, 509, 509, 500}, 
		  new int[] {190, 188, 191, 191}, 
		  4);
		gc.setColor(new Color(237, 237, 147, 255));
		gc.setStroke(2);
		gc.drawLine(482, 190, 465 ,195);
		gc.setColor(new Color(255, 255, 193, 255));
		gc.setStroke(2);
		gc.drawLine(474, 186, 454 ,193);
		gc.setColor(new Color(255, 187, 73, 255));
		gc.fillRect(442, 184, 25 ,2);
		gc.setColor(new Color(2, 4, 16, 255));
		gc.setStroke(1);
		gc.drawLine(463, 184, 463 ,186);
		gc.setColor(new Color(2, 4, 16, 255));
		gc.setStroke(1);
		gc.drawLine(453, 184, 453 ,186);
		gc.setColor(new Color(2, 4, 16, 255));
		gc.setStroke(2);
		gc.drawLine(443, 183, 443 ,187);
		gc.setColor(new Color(241, 223, 157, 255));
		gc.setStroke(2);
		gc.drawLine(441, 184, 429 ,189);
		gc.setColor(new Color(10, 26, 26, 255));
		gc.setStroke(2);
		gc.drawLine(436, 185, 435 ,189);
		gc.setColor(new Color(10, 26, 26, 255));
		gc.setStroke(1);
		gc.drawLine(430, 187, 430 ,189);
		gc.setColor(new Color(255, 193, 44, 255));
		gc.fillPolygon(
		  new int[] {429, 436, 436, 429}, 
		  new int[] {161, 157, 171, 174}, 
		  4);
		gc.setColor(new Color(28, 0, 43, 255));
		gc.setStroke(1);
		gc.drawLine(436, 163, 428 ,166);
		gc.setColor(new Color(0, 1, 16, 255));
		gc.setStroke(1);
		gc.drawLine(435, 169, 427 ,171);
		gc.setColor(new Color(0, 1, 16, 255));
		gc.setStroke(1);
		gc.drawLine(436, 159, 431 ,162);
		gc.setColor(new Color(235, 228, 158, 255));
		gc.setStroke(1);
		gc.drawLine(556, 185, 537 ,188);
		gc.setColor(new Color(235, 228, 158, 255));
		gc.fillRect(521, 190, 3 ,2);
		gc.setColor(new Color(235, 228, 158, 255));
		gc.fillRect(526, 178, 2 ,4);
		gc.setColor(new Color(235, 228, 158, 255));
		gc.fillRect(517, 183, 2 ,1);
	}

	private void drawingPart2() {
		/* *********************************************
		 * p42_buildingsForegroundR.csv
		 * *********************************************/

		 gc.setColor(new Color(242, 184, 0, 255));
		 gc.fillPolygon(
			 new int[] {-1, 51, 59, 91, 110, 141, 141, 153, 155, 125, 129, 139, 158, 153, -4, -13}, 
			 new int[] {170, 180, 185, 194, 191, 182, 198, 200, 208, 208, 215, 219, 220, 238, 249, 166}, 
			 16);
		 gc.setColor(new Color(242, 184, 0, 255));
		 gc.fillPolygon(
			 new int[] {566, 532, 527, 516, 500, 487, 484, 460, 447, 439, 434, 424, 415, 395, 380, 362, 354, 364, 422, 576, 576}, 
			 new int[] {196, 199, 203, 203, 199, 199, 202, 202, 200, 206, 204, 206, 209, 211, 214, 217, 227, 240, 257, 247, 213}, 
			 21);
		 gc.setColor(new Color(122, 158, 130, 255));
		 gc.fillPolygon(
			 new int[] {214, 203, 191, 181, 159, 153, 147, 133, 125, 130, 146, 164, 192, 207, 230, 244, 267, 286, 301, 317, 328, 343, 353, 360, 368, 371, 362, 352, 345, 334, 328, 323, 316, 310, 277, 237}, 
			 new int[] {186, 191, 200, 206, 205, 202, 209, 209, 211, 215, 221, 225, 230, 230, 230, 229, 227, 229, 226, 224, 224, 224, 223, 221, 219, 215, 215, 215, 215, 213, 210, 206, 203, 198, 187, 192}, 
			 36);
		 gc.setColor(new Color(246, 167, 22, 255));
		 gc.fillPolygon(
			 new int[] {-2, 11, 20, 35, 54, 75, 89, 103, 114, 127, 135, 142, 146, 149, 142, 134, 123, 105, 91, 70, 55, 38, 23, -1}, 
			 new int[] {151, 155, 158, 166, 170, 176, 178, 181, 183, 183, 183, 185, 186, 192, 194, 197, 196, 198, 197, 193, 191, 188, 184, 176}, 
			 24);
 
		 /* *********************************************
			* p50_streetLightLeft.csv
			* *********************************************/
 
		 gc.setColor(new Color(2, 40, 32, 50));
		 gc.fillPolygon(
			 new int[] {275, 276, 276, 275, 278, 282, 282, 282, 281}, 
			 new int[] {244, 254, 257, 259, 262, 261, 256, 250, 243}, 
			 9);
		 gc.setColor(new Color(16, 52, 43, 50));
		 gc.fillPolygon(
			 new int[] {288, 289, 289, 289, 295, 297, 298, 297, 295}, 
			 new int[] {245, 251, 257, 259, 261, 259, 253, 246, 242}, 
			 9);
		 gc.setColor(new Color(7, 57, 47, 50));
		 gc.fillPolygon(
			 new int[] {301, 300, 300, 304, 306, 308, 305}, 
			 new int[] {240, 247, 251, 259, 254, 242, 238}, 
			 7);
		 gc.setColor(new Color(7, 15, 28, 255));
		 gc.fillPolygon(
			 new int[] {256, 255, 254, 253, 255, 259, 258, 258}, 
			 new int[] {243, 245, 249, 254, 258, 258, 249, 243}, 
			 8);
 
		 /* *********************************************
			* p62_reflectionsMiddleBack.csv
			* *********************************************/
 
		 gc.setColor(new Color(3, 4, 6, 255));
		 gc.fillPolygon(
			 new int[] {238, 239, 241, 241, 239, 241, 241, 239, 239, 237, 233, 231, 231, 227, 233, 238, 242, 240, 246, 251, 254, 251, 256, 272, 259, 255, 252, 254, 255, 254, 252, 253, 256, 257, 255, 254, 252, 251, 252, 253, 255, 254, 253, 251, 247}, 
			 new int[] {266, 270, 275, 276, 279, 281, 285, 288, 293, 294, 301, 307, 311, 316, 316, 315, 320, 325, 329, 328, 324, 322, 322, 322, 318, 316, 314, 309, 307, 302, 303, 299, 296, 292, 290, 296, 298, 293, 287, 284, 278, 275, 272, 265, 265}, 
			 45);
		 gc.setColor(new Color(0, 28, 19, 255));
		 gc.fillPolygon(
			 new int[] {324, 323, 321, 321, 321, 321, 319, 321, 321, 322, 322, 321, 323, 322, 323, 326, 328, 327, 330, 335, 339, 341, 339, 341, 338, 340, 339, 339, 339, 338, 338, 337, 335, 333, 331, 329, 328, 328, 327, 326, 327}, 
			 new int[] {279, 283, 288, 294, 300, 302, 306, 310, 313, 315, 319, 322, 325, 331, 334, 338, 339, 345, 346, 348, 352, 349, 340, 335, 331, 326, 321, 311, 304, 299, 293, 288, 284, 282, 278, 282, 288, 297, 297, 291, 284}, 
			 41);
		 gc.setColor(new Color(251, 206, 55, 255));
		 gc.fillPolygon(
			 new int[] {283, 278, 274, 275, 279, 282, 286, 287, 283}, 
			 new int[] {308, 307, 308, 313, 311, 311, 311, 310, 308}, 
			 9);
		 gc.setColor(new Color(213, 194, 91, 255));
		 gc.fillPolygon(
			 new int[] {272, 278, 279, 280, 281, 278, 275, 274, 274, 273}, 
			 new int[] {317, 316, 317, 322, 329, 330, 328, 324, 321, 317}, 
			 10);
		 gc.setColor(new Color(201, 170, 30, 255));
		 gc.fillPolygon(
			 new int[] {276, 271, 273, 275, 279, 277}, 
			 new int[] {335, 338, 340, 342, 339, 336}, 
			 6);
		 gc.setColor(new Color(210, 191, 133, 255));
		 gc.fillPolygon(
			 new int[] {272, 268, 264, 270}, 
			 new int[] {342, 342, 344, 344}, 
			 4);
		 gc.setColor(new Color(218, 111, 33, 255));
		 gc.fillPolygon(
			 new int[] {275, 269, 266, 270, 274, 276, 273}, 
			 new int[] {347, 348, 352, 354, 356, 351, 347}, 
			 7);
		 gc.setColor(new Color(237, 197, 63, 255));
		 gc.fillPolygon(
			 new int[] {265, 261, 258, 262, 264, 269, 270, 267}, 
			 new int[] {363, 363, 367, 370, 373, 374, 367, 361}, 
			 8);
		 gc.setColor(new Color(226, 165, 50, 255));
		 gc.fillPolygon(
			 new int[] {258, 251, 255, 256, 260, 265, 268, 265, 268, 262}, 
			 new int[] {375, 378, 381, 385, 389, 389, 384, 382, 379, 376}, 
			 10);
 
		 /* *********************************************
			* p63_reflectionsMiddle.csv
			* *********************************************/
 
		 gc.setColor(new Color(255, 90, 42, 255));
		 gc.fillRect(169, 45, 23 ,135);
		 gc.setColor(new Color(255, 90, 42, 255));
		 gc.fillRect(367, 59, 14 ,99);
		 gc.setColor(new Color(255, 225, 94, 255));
		 gc.fillRect(391, 3, 25 ,116);
		 gc.setColor(new Color(250, 85, 37, 255));
		 gc.fillRect(169, 45, 8 ,135);
		 gc.setColor(new Color(250, 85, 37, 255));
		 gc.fillRect(374, 59, 5 ,99);
		 gc.setColor(new Color(245, 215, 84, 255));
		 gc.fillRect(406, 3, 9 ,115);
 
		 /* *********************************************
			* p71_signs.csv
			* *********************************************/
 
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(-23, 95, 65 ,52);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(46, 123, 47 ,41);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(109, 142, 37 ,36);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(141, 159, 28 ,28);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(165, 169, 24 ,19);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(190, 181, 13 ,17);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(342, 175, 19 ,15);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(353, 165, 25 ,21);
		 gc.setColor(new Color(240, 161, 30, 255));
		 gc.fillOval(369, 146, 31 ,28);
		 gc.setColor(new Color(254, 125, 59, 255));
		 gc.fillOval(391, 134, 33 ,29);
		 gc.setColor(new Color(255, 90, 45, 255));
		 gc.fillOval(414, 110, 43 ,36);
		 gc.setColor(new Color(255, 90, 45, 255));
		 gc.fillOval(451, 73, 60 ,51);
		 gc.setColor(new Color(255, 90, 45, 255));
		 gc.fillOval(505, 28, 60 ,65);
		 gc.setColor(new Color(248, 183, 39, 255));
		 gc.fillOval(248, 85, 17 ,16);
		 gc.setColor(new Color(248, 183, 39, 255));
		 gc.fillOval(261, 116, 14 ,12);
		 gc.setColor(new Color(248, 183, 39, 255));
		 gc.fillOval(269, 139, 9 ,8);
		 gc.setColor(new Color(248, 183, 39, 255));
		 gc.fillOval(275, 153, 9 ,7);
		 gc.setColor(new Color(255, 189, 44, 255));
		 gc.fillRect(281, 165, 2 ,2);
		 gc.setColor(new Color(255, 189, 44, 255));
		 gc.fillRect(283, 172, 2 ,2);
		 gc.setColor(new Color(3, 21, 9, 255));
		 gc.fillPolygon(
			 new int[] {221, 254, 258, 257, 257, 258, 259, 260, 262, 265, 265, 260, 259, 256, 256, 259, 262, 263, 265, 261, 258, 253, 250, 246, 249, 253, 253, 255, 254, 251, 231}, 
			 new int[] {77, 73, 73, 70, 66, 65, 68, 72, 72, 72, 73, 73, 75, 77, 80, 83, 85, 87, 90, 86, 85, 86, 90, 95, 87, 82, 80, 77, 74, 75, 75}, 
			 31);
		 gc.setColor(new Color(3, 21, 9, 255));
		 gc.fillPolygon(
			 new int[] {228, 254, 258, 259, 229}, 
			 new int[] {72, 72, 70, 74, 74}, 
			 5);
		 gc.setColor(new Color(3, 21, 9, 255));
		 gc.setStroke(1);
		 gc.drawLine(233, 106, 268 ,102);
		 gc.setColor(new Color(3, 21, 9, 255));
		 gc.setStroke(1);
		 gc.drawLine(266, 103, 267 ,105);
		 gc.setColor(new Color(3, 21, 9, 255));
		 gc.setStroke(1);
		 gc.drawLine(267, 106, 267 ,114);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {267, 267, 262, 261, 262, 265, 272, 274, 274, 270, 268, 268}, 
			 new int[] {110, 113, 116, 119, 120, 117, 117, 120, 117, 113, 110, 104}, 
			 12);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {251, 260, 256}, 
			 new int[] {87, 86, 83}, 
			 3);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {272, 274, 277, 277, 279, 280, 275, 274, 269, 269, 272, 271}, 
			 new int[] {133, 132, 134, 137, 139, 142, 142, 140, 141, 137, 136, 133}, 
			 12);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {275, 278, 282, 284, 282, 280, 278, 277}, 
			 new int[] {155, 153, 156, 154, 151, 149, 149, 151}, 
			 8);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {-14, -9, -2, 7, 27, 31, 36, 34, 25, 21, 19, 22, 20, 17, 15, 11, 7, -3, -9, -13, -12}, 
			 new int[] {139, 140, 143, 145, 145, 143, 139, 144, 151, 154, 159, 288, 293, 162, 156, 152, 151, 147, 145, 140, 138}, 
			 21);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {52, 53, 57, 62, 71, 74, 85, 91, 90, 85, 82, 78, 74, 75, 73, 71, 69, 67, 64, 59, 55, 52}, 
			 new int[] {159, 159, 160, 164, 165, 165, 159, 155, 158, 163, 169, 174, 179, 272, 272, 178, 175, 170, 168, 165, 161, 158}, 
			 22);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {111, 111, 114, 117, 120, 127, 132, 137, 140, 143, 142, 139, 134, 131, 129, 130, 128, 129, 129, 128, 128, 110}, 
			 new int[] {163, 164, 167, 172, 174, 174, 174, 172, 171, 171, 175, 180, 184, 185, 191, 205, 219, 236, 247, 257, 186, 169}, 
			 22);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {146, 147, 151, 156, 160, 162, 167, 166, 164, 160, 159, 156, 157, 156, 154, 154, 152, 147, 145}, 
			 new int[] {183, 185, 188, 189, 187, 185, 184, 186, 190, 193, 195, 200, 226, 228, 199, 193, 190, 188, 185}, 
			 19);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {171, 174, 179, 183, 185, 181, 179, 180, 179, 177, 171, 170, 170}, 
			 new int[] {188, 189, 190, 188, 187, 193, 195, 227, 229, 194, 190, 189, 187}, 
			 13);
		 gc.setColor(new Color(0, 7, 0, 255));
		 gc.fillPolygon(
			 new int[] {191, 191, 191, 196, 200, 201, 199, 196, 197, 196, 195, 194, 190, 189}, 
			 new int[] {197, 197, 198, 197, 195, 195, 200, 207, 231, 233, 204, 202, 202, 199}, 
			 14);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.fillPolygon(
			 new int[] {516, 526, 530, 540, 548, 551, 548, 543, 538, 537, 541, 538, 534, 532, 527, 521, 515, 512}, 
			 new int[] {90, 93, 93, 93, 92, 91, 94, 97, 99, 100, 295, 296, 103, 98, 99, 97, 93, 88}, 
			 18);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.fillPolygon(
			 new int[] {458, 464, 468, 472, 476, 481, 486, 493, 499, 505, 506, 504, 499, 492, 490, 488, 487, 489, 486, 483, 480, 476, 470, 468}, 
			 new int[] {118, 119, 121, 123, 124, 125, 125, 123, 120, 117, 118, 122, 124, 126, 127, 129, 129, 257, 257, 129, 128, 125, 126, 125}, 
			 24);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.fillPolygon(
			 new int[] {425, 431, 437, 443, 447, 452, 453, 449, 447, 444, 443, 441, 441, 441, 439, 437, 436, 434, 431, 428, 426}, 
			 new int[] {144, 147, 147, 146, 144, 142, 141, 148, 149, 150, 150, 152, 156, 222, 224, 155, 154, 153, 151, 148, 147}, 
			 21);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.setStroke(2);
		 gc.drawLine(408, 165, 411 ,239);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.setStroke(1);
		 gc.drawLine(387, 176, 390 ,251);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.setStroke(1);
		 gc.drawLine(368, 189, 368 ,242);
		 gc.setColor(new Color(8, 9, 1, 255));
		 gc.setStroke(1);
		 gc.drawLine(354, 191, 356 ,238);
 
		 /* *********************************************
			* p72_lamps.csv
			* *********************************************/
 
		 gc.setStroke(1);
		 gc.setColor(new Color(255, 150, 40, 255));
		 gc.drawRect(172, 47, 15 ,12);
		 gc.setColor(new Color(255, 150, 40, 255));
		 gc.drawRect(173, 62, 4 ,17);
		 gc.setColor(new Color(255, 150, 40, 255));
		 gc.drawRect(179, 65, 8 ,13);
		 gc.setColor(new Color(255, 150, 40, 255));
		 gc.drawRect(173, 89, 13 ,72);
 
		 /* *********************************************
			* p72_rectanglesUnfilled.csv
			* *********************************************/
 
		 gc.setColor(new Color(222, 219, 202, 255));
		 gc.drawOval(395, 7, 16 ,15);
		 gc.setColor(new Color(222, 219, 202, 255));
		 gc.drawOval(397, 27, 15 ,10);
		 gc.setColor(new Color(222, 219, 202, 255));
		 gc.drawOval(399, 44, 15 ,17);
		 gc.setColor(new Color(222, 219, 202, 255));
		 gc.drawOval(399, 71, 10 ,10);
		 gc.setColor(new Color(222, 219, 202, 255));
		 gc.drawOval(398, 97, 12 ,15);
 
		 /* *********************************************
			* p73_ovalsUnfilled.csv
			* *********************************************/
 
		 gc.setColor(new Color(243, 171, 87, 255));
		 gc.drawPolygon(
			 new int[] {369, 379, 373, 379, 374, 380, 376, 381, 376, 380, 376, 371}, 
			 new int[] {60, 63, 69, 79, 88, 97, 105, 116, 128, 137, 145, 151}, 
			 12);
 
		 /* *********************************************
			* p74_polygonUnfilled.csv
			* *********************************************/
 
		 gc.setColor(new Color(11, 58, 74, 255));
		 gc.fillPolygon(
			 new int[] {0, 3, 1, 1, 8, 6, 7, 10, 11, 12, 12, 17, 17, 19, 22, 23, 22, 28, 27, 26, 27, 29, 30, 34, 50, 50, 51, 62, 66, 71, 70, 61, 59, 63, 71, 75, 70, 69, 73, 75, 79, 79, 82, 84, 84, 87, 91, 91, 89, 89, 90, 91, 94, 93, 90, 91, 94, 99, 102, 107, 111, 110, 113, 113, 111, 115, 116, 119, 124, 122, 125, 127, 128, 129, 132, 132, 134, 136, 134, 134, 137, 136, 142, 141, 144, 145, 146, 144, 147, 149, 150, 152, 151, 150, 150, 150, 157, 159, 161, 163, 168, 169, 169, 171, 173, 173, 172, 175, 175, 180, 179, 182, 183, 184, 184, 189, 188, 187, 193, 193, 191, 192, 192, 191, 190, -12, -14}, 
			 new int[] {209, 211, 217, 219, 217, 214, 211, 210, 216, 222, 223, 217, 212, 210, 210, 212, 218, 215, 214, 211, 210, 207, 206, 204, 199, 194, 199, 200, 202, 203, 204, 207, 210, 215, 212, 214, 216, 219, 219, 223, 219, 212, 211, 213, 218, 224, 223, 221, 222, 217, 217, 220, 220, 213, 213, 211, 207, 205, 204, 206, 209, 210, 213, 215, 217, 219, 217, 216, 221, 222, 223, 216, 215, 217, 218, 213, 214, 216, 220, 220, 220, 212, 212, 217, 215, 213, 217, 218, 220, 232, 231, 229, 221, 218, 216, 214, 217, 219, 214, 217, 213, 214, 217, 219, 219, 214, 215, 212, 215, 217, 220, 218, 216, 215, 210, 211, 213, 216, 220, 226, 228, 230, 235, 242, 248, 311, 209}, 
			 127);
		 gc.setColor(new Color(2, 2, 2, 255));
		 gc.fillPolygon(
			 new int[] {146, 148, 149, 149, 153, 151, 153, 152, 150, 143, 135, 124, 105, 57, 3, -18, -17, -17, -15, -13, -13, -13, -7, -1, 3, 1, 4, 7, 7, 6, 8, 11, 13, 17, 17, 21, 23, 21, 24, 30, 27, 27, 30, 39, 52, 65, 71, 67, 63, 60, 63, 66, 73, 70, 71, 73, 75, 76, 79, 80, 82, 84, 86, 89, 90, 90, 91, 92, 95, 94, 92, 90, 90, 93, 100, 105, 108, 111, 112, 112, 115, 118, 121, 123, 122, 125, 129, 128, 132, 132, 135, 133, 137, 137, 138, 141, 141, 143, 146}, 
			 new int[] {214, 234, 259, 271, 279, 286, 292, 300, 302, 303, 304, 309, 319, 334, 347, 343, 322, 282, 261, 242, 228, 222, 209, 209, 212, 219, 220, 218, 216, 213, 211, 212, 223, 218, 212, 211, 212, 216, 217, 215, 213, 211, 208, 203, 200, 201, 204, 206, 207, 210, 213, 213, 214, 216, 219, 219, 222, 223, 221, 214, 212, 216, 222, 224, 223, 219, 217, 219, 218, 215, 214, 213, 211, 209, 205, 206, 209, 212, 215, 218, 219, 217, 218, 220, 222, 224, 220, 217, 219, 215, 217, 219, 220, 217, 214, 215, 218, 216, 215}, 
			 99);
		 gc.setColor(new Color(17, 81, 59, 100));
		 gc.fillPolygon(
			 new int[] {141, 147, 148, 147, 147, 148, 152, 154, 155, 154, 155, 155, 156, 155, 154, 146, 142, 146, 143}, 
			 new int[] {220, 220, 222, 226, 231, 235, 235, 236, 243, 251, 258, 260, 263, 270, 281, 282, 270, 250, 235}, 
			 19);
		 gc.setColor(new Color(16, 59, 76, 255));
		 gc.fillPolygon(
			 new int[] {190, 194, 195, 197, 196, 196, 196, 198, 200, 200, 204, 202, 204, 206, 208, 208, 209, 212, 215, 218, 216, 219, 218, 220, 220, 221, 222, 221, 222, 224, 227, 228, 228, 231, 231, 234, 235, 234, 234, 231, 224, 220, 218, 215, 216, 214, 207, 199, 188, 179, 165, 157, 149, 155}, 
			 new int[] {238, 239, 239, 236, 233, 230, 228, 227, 227, 223, 223, 221, 220, 223, 226, 224, 222, 222, 224, 225, 228, 229, 232, 234, 236, 236, 232, 227, 226, 225, 226, 230, 225, 226, 229, 234, 237, 241, 243, 244, 245, 249, 254, 254, 260, 264, 264, 261, 266, 274, 283, 281, 261, 240}, 
			 54);
 
		 /* *********************************************
			* p81_sidePeopleLeft.csv
			* *********************************************/
 
		 gc.setColor(new Color(15, 33, 45, 255));
		 gc.fillPolygon(
			 new int[] {565, 560, 559, 555, 553, 550, 547, 545, 544, 540, 539, 537, 537, 534, 534, 531, 532, 525, 526, 523, 522, 521, 520, 514, 511, 509, 509, 506, 506, 503, 503, 500, 498, 496, 495, 495, 494, 491, 491, 495, 493, 493, 493, 490, 489, 488, 487, 485, 481, 480, 479, 477, 469, 465, 462, 461, 459, 461, 456, 456, 451, 448, 448, 444, 446, 444, 442, 440, 439, 436, 436, 434, 432, 433, 429, 430, 427, 426, 424, 423, 418, 415, 415, 413, 411, 411, 409, 409, 408, 407, 405, 403, 403, 401, 399, 398, 401, 401, 400, 395, 393, 396, 396, 393, 393, 391, 392, 387, 387, 385, 384, 384, 384, 378, 378, 376, 375, 373, 371, 371, 367, 365, 363, 361, 360, 357, 357, 354, 350, 347, 345, 341, 338, 333, 335, 365, 436, 577, 576}, 
			 new int[] {205, 205, 211, 211, 206, 207, 212, 212, 202, 203, 208, 205, 200, 203, 211, 212, 204, 204, 210, 209, 203, 204, 208, 210, 215, 214, 210, 211, 215, 213, 208, 206, 207, 205, 203, 204, 210, 212, 215, 216, 220, 220, 217, 218, 223, 223, 209, 209, 208, 206, 206, 209, 209, 213, 216, 217, 219, 223, 223, 215, 216, 220, 224, 223, 218, 213, 212, 212, 215, 215, 211, 209, 213, 216, 217, 212, 210, 208, 207, 210, 211, 212, 209, 207, 209, 214, 216, 214, 215, 215, 213, 212, 214, 218, 217, 214, 211, 211, 210, 209, 212, 214, 216, 218, 215, 214, 216, 216, 218, 217, 216, 216, 218, 220, 217, 218, 217, 217, 220, 221, 219, 222, 219, 219, 221, 218, 221, 222, 220, 222, 222, 221, 221, 223, 237, 251, 273, 314, 211}, 
			 139);
 
		 /* *********************************************
			* p82_sidePeopleRight.csv
			* *********************************************/
 
		 gc.setColor(new Color(255, 82, 15, 255));
		 gc.fillPolygon(
			 new int[] {210, 203, 198, 194, 193, 183, 181, 185, 192, 194, 196, 199, 203, 203, 198, 205, 205, 202, 202, 207, 212, 210, 199}, 
			 new int[] {256, 256, 253, 254, 256, 255, 255, 258, 259, 263, 265, 264, 264, 263, 262, 261, 260, 260, 257, 259, 257, 256, 255}, 
			 23);
		 gc.setColor(new Color(255, 111, 32, 255));
		 gc.fillPolygon(
			 new int[] {194, 193, 193, 193, 190, 192, 192, 198, 197, 194, 196, 198, 203, 203, 200, 197, 197}, 
			 new int[] {265, 268, 272, 273, 275, 276, 278, 277, 276, 274, 273, 274, 271, 269, 269, 268, 268}, 
			 17);
		 gc.setColor(new Color(240, 115, 83, 255));
		 gc.fillPolygon(
			 new int[] {187, 187, 195, 197, 194, 196, 192, 193, 195, 197, 198, 200, 201, 199, 199, 200, 198}, 
			 new int[] {279, 282, 281, 283, 285, 289, 288, 291, 292, 295, 295, 290, 286, 282, 282, 280, 279}, 
			 17);
		 gc.setColor(new Color(244, 74, 41, 255));
		 gc.fillPolygon(
			 new int[] {195, 185, 184, 184, 179, 173, 170, 171, 178, 178, 171, 171, 180, 178, 172, 172, 174, 184, 186, 191, 193}, 
			 new int[] {288, 288, 284, 279, 279, 279, 282, 282, 282, 284, 284, 285, 286, 288, 289, 292, 295, 295, 292, 292, 294}, 
			 21);
		 gc.setColor(new Color(255, 98, 62, 255));
		 gc.fillPolygon(
			 new int[] {175, 185, 185, 181, 177, 174, 173, 179, 175}, 
			 new int[] {297, 297, 298, 302, 303, 305, 302, 300, 299}, 
			 9);
		 gc.setColor(new Color(254, 83, 27, 255));
		 gc.fillPolygon(
			 new int[] {176, 172, 174, 175, 172, 173, 173, 174, 175, 174, 175, 176, 177, 180, 176, 180, 179, 180, 186, 188, 191, 194, 195, 192, 190, 183, 190, 190, 190, 188, 183, 184, 185, 185, 189, 188, 189, 189, 189, 191, 192, 180}, 
			 new int[] {305, 310, 321, 327, 339, 342, 347, 350, 360, 368, 377, 381, 389, 390, 391, 395, 399, 401, 402, 396, 401, 395, 392, 384, 381, 382, 379, 373, 369, 367, 364, 361, 357, 353, 342, 336, 332, 328, 320, 312, 307, 307}, 
			 42);
		 gc.setColor(new Color(249, 120, 65, 255));
		 gc.fillPolygon(
			 new int[] {189, 199, 195, 196, 197, 199, 199, 197, 196, 194, 194, 193, 191, 190, 186, 185, 183, 184}, 
			 new int[] {331, 331, 335, 340, 345, 349, 351, 352, 354, 358, 363, 360, 356, 353, 353, 355, 350, 337}, 
			 18);
		 gc.setColor(new Color(255, 149, 84, 255));
		 gc.fillPolygon(
			 new int[] {199, 213, 214, 217, 220, 226, 225, 224, 223, 217, 212, 215, 195}, 
			 new int[] {348, 349, 350, 353, 355, 354, 352, 349, 347, 346, 347, 348, 348}, 
			 13);
		 gc.setColor(new Color(255, 96, 42, 255));
		 gc.fillPolygon(
			 new int[] {191, 194, 198, 207, 199, 194, 196, 196, 199, 198, 198, 200, 198, 199, 201, 200, 196, 198, 196, 196, 193, 197, 194, 197, 193, 192, 192}, 
			 new int[] {371, 370, 371, 372, 371, 373, 375, 378, 380, 382, 386, 388, 391, 395, 398, 400, 399, 395, 392, 391, 391, 387, 383, 380, 378, 377, 374}, 
			 27);
		 gc.setColor(new Color(230, 84, 69, 255));
		 gc.fillPolygon(
			 new int[] {201, 205, 208, 208, 206, 207, 206, 204, 202, 204, 204, 201, 202}, 
			 new int[] {380, 381, 381, 383, 386, 389, 392, 392, 392, 388, 385, 384, 381}, 
			 13);
		 gc.setColor(new Color(246, 236, 43, 255));
		 gc.fillPolygon(
			 new int[] {192, 196, 197, 195, 195, 193}, 
			 new int[] {318, 320, 323, 323, 322, 320}, 
			 6);
		 gc.setColor(new Color(255, 255, 98, 255));
		 gc.fillPolygon(
			 new int[] {196, 193, 190, 194, 198, 196}, 
			 new int[] {313, 314, 315, 317, 315, 314}, 
			 6);
		 gc.setColor(new Color(255, 255, 98, 255));
		 gc.fillPolygon(
			 new int[] {197, 192, 195, 198}, 
			 new int[] {309, 310, 312, 311}, 
			 4);
		 gc.setColor(new Color(194, 185, 0, 255));
		 gc.fillPolygon(
			 new int[] {195, 193, 193, 198, 198}, 
			 new int[] {303, 305, 308, 307, 304}, 
			 5);
		 gc.setColor(new Color(255, 157, 150, 255));
		 gc.fillPolygon(
			 new int[] {199, 202, 220, 210}, 
			 new int[] {301, 302, 302, 300}, 
			 4);
		 gc.setColor(new Color(254, 76, 6, 255));
		 gc.fillPolygon(
			 new int[] {167, 157, 156, 157, 166}, 
			 new int[] {392, 393, 395, 398, 395}, 
			 5);
		 gc.setColor(new Color(254, 76, 6, 255));
		 gc.fillPolygon(
			 new int[] {169, 171, 171}, 
			 new int[] {385, 394, 388}, 
			 3);
		 gc.setColor(new Color(255, 118, 73, 255));
		 gc.fillPolygon(
			 new int[] {185, 176, 169, 163, 176, 185}, 
			 new int[] {261, 259, 260, 263, 262, 263}, 
			 6);
		 gc.setColor(new Color(232, 167, 11, 255));
		 gc.fillPolygon(
			 new int[] {155, 154, 160, 167, 165, 159}, 
			 new int[] {281, 284, 284, 284, 281, 282}, 
			 6);
		 gc.setColor(new Color(238, 225, 87, 255));
		 gc.fillPolygon(
			 new int[] {152, 156, 162, 167, 167, 156}, 
			 new int[] {288, 290, 290, 291, 286, 287}, 
			 6);
		 gc.setColor(new Color(235, 178, 0, 255));
		 gc.fillPolygon(
			 new int[] {164, 161, 155, 151, 156, 167, 166}, 
			 new int[] {292, 293, 294, 295, 297, 298, 293}, 
			 7);
		 gc.setColor(new Color(221, 141, 26, 255));
		 gc.fillPolygon(
			 new int[] {153, 154, 153, 157, 157, 159, 161, 155, 151, 153, 154, 158, 161, 162, 160, 159, 165, 165, 165, 166, 167, 164, 162, 165, 166, 166, 167, 169, 171, 173, 173, 170, 167, 167, 167}, 
			 new int[] {298, 303, 311, 314, 317, 320, 321, 324, 323, 328, 331, 331, 332, 333, 336, 338, 338, 337, 334, 330, 327, 327, 326, 323, 318, 315, 312, 309, 307, 307, 305, 305, 305, 302, 299}, 
			 35);
		 gc.setColor(new Color(236, 221, 66, 255));
		 gc.fillPolygon(
			 new int[] {153, 150, 147, 146, 143, 142, 143, 150, 150, 153}, 
			 new int[] {327, 325, 325, 327, 328, 328, 331, 331, 330, 331}, 
			 10);
		 gc.setColor(new Color(222, 235, 119, 255));
		 gc.fillPolygon(
			 new int[] {151, 138, 129, 136}, 
			 new int[] {295, 295, 295, 296}, 
			 4);
		 gc.setColor(new Color(229, 181, 57, 255));
		 gc.fillPolygon(
			 new int[] {142, 137, 128, 125, 134}, 
			 new int[] {306, 304, 305, 305, 306}, 
			 5);
		 gc.setColor(new Color(203, 168, 40, 255));
		 gc.fillPolygon(
			 new int[] {136, 132, 127, 126, 126, 126, 128, 134, 133, 125, 126, 126, 126, 126, 125, 125, 127, 134, 137, 142, 144, 144, 144, 142, 139, 141, 137, 141, 147, 151, 152, 146, 145, 144, 142, 139, 137, 142, 144, 139, 136}, 
			 new int[] {308, 310, 310, 312, 313, 316, 317, 317, 319, 319, 321, 325, 327, 329, 335, 339, 342, 340, 340, 341, 334, 332, 328, 326, 324, 319, 318, 318, 316, 316, 313, 315, 314, 311, 309, 311, 308, 305, 305, 304, 309}, 
			 41);
		 gc.setColor(new Color(210, 157, 61, 255));
		 gc.fillPolygon(
			 new int[] {126, 127, 126, 133, 139, 136, 130, 128, 133, 138, 141, 143, 144, 144, 142, 143, 142, 137}, 
			 new int[] {345, 347, 351, 352, 352, 355, 358, 359, 361, 361, 362, 359, 353, 350, 349, 345, 344, 344}, 
			 18);
		 gc.setColor(new Color(215, 220, 78, 255));
		 gc.fillPolygon(
			 new int[] {122, 118, 120, 121, 119, 121, 126, 122, 126, 127, 123, 122, 123}, 
			 new int[] {305, 307, 311, 315, 320, 318, 316, 316, 315, 312, 311, 310, 307}, 
			 13);
		 gc.setColor(new Color(246, 221, 32, 255));
		 gc.fillPolygon(
			 new int[] {120, 119, 120, 118, 112, 116, 121, 118, 118, 119, 119, 120, 120, 120, 121, 120, 120, 122, 123, 124}, 
			 new int[] {322, 326, 327, 328, 326, 328, 328, 332, 334, 336, 338, 343, 346, 352, 355, 348, 338, 333, 328, 324}, 
			 20);
		 gc.setColor(new Color(255, 154, 50, 255));
		 gc.fillPolygon(
			 new int[] {98, 93, 87, 81, 80, 81, 79, 83, 82, 81, 81, 79, 77, 82, 85, 88, 88, 92, 94, 91, 91, 94, 89, 88, 90, 94, 96, 90, 86, 85, 88, 93, 96, 99, 96, 90}, 
			 new int[] {296, 294, 293, 296, 298, 301, 302, 307, 310, 312, 313, 316, 317, 316, 319, 318, 314, 314, 313, 311, 309, 307, 306, 306, 302, 302, 301, 300, 300, 299, 297, 297, 296, 296, 294, 293}, 
			 36);
		 gc.setColor(new Color(255, 86, 39, 255));
		 gc.fillPolygon(
			 new int[] {81, 78, 84, 84, 80, 78, 83, 79, 83, 84, 89, 94, 99, 95, 93, 94, 89, 89, 93, 95, 89}, 
			 new int[] {312, 315, 316, 318, 321, 323, 323, 329, 330, 331, 330, 328, 326, 324, 322, 321, 319, 316, 314, 310, 311}, 
			 21);
		 gc.setColor(new Color(216, 146, 35, 255));
		 gc.fillPolygon(
			 new int[] {86, 81, 82, 79, 81, 78, 74, 69, 66, 63, 70, 78, 84, 85, 94, 97, 92, 90, 88, 90, 89}, 
			 new int[] {343, 342, 346, 350, 352, 353, 351, 352, 351, 354, 354, 355, 354, 355, 355, 355, 353, 350, 349, 344, 342}, 
			 21);
		 gc.setColor(new Color(238, 153, 47, 255));
		 gc.fillPolygon(
			 new int[] {75, 73, 73, 73, 72, 73, 74, 73, 72, 73, 74, 84, 84, 82, 86, 86, 88, 89, 87, 90, 87, 84, 87, 87, 84, 80}, 
			 new int[] {360, 362, 366, 369, 372, 374, 378, 382, 385, 399, 399, 399, 397, 391, 389, 384, 383, 376, 373, 371, 371, 370, 364, 359, 359, 359}, 
			 26);
		 gc.setColor(new Color(255, 204, 26, 255));
		 gc.fillPolygon(
			 new int[] {61, 72, 72, 66, 63, 64, 70, 72, 71, 66, 70, 72, 72, 71, 70, 66, 57, 63, 62, 61, 63, 66, 66, 61, 62}, 
			 new int[] {366, 365, 369, 369, 369, 372, 372, 374, 376, 376, 379, 381, 385, 391, 396, 404, 403, 394, 389, 386, 383, 382, 380, 380, 374}, 
			 25);
		 gc.setColor(new Color(243, 61, 48, 255));
		 gc.fillPolygon(
			 new int[] {50, 51, 58, 62, 57, 57, 56, 53, 54, 55, 54, 57, 58, 60, 55, 52, 52, 50, 48, 45, 43, 50, 51, 50, 50, 49, 51, 49, 52, 50, 48}, 
			 new int[] {305, 305, 306, 308, 310, 312, 313, 317, 319, 323, 327, 331, 333, 334, 334, 337, 340, 340, 335, 334, 332, 331, 329, 327, 324, 321, 320, 318, 314, 311, 309}, 
			 31);
		 gc.setColor(new Color(253, 78, 51, 255));
		 gc.fillPolygon(
			 new int[] {53, 48, 51, 51, 56, 61, 54}, 
			 new int[] {341, 343, 345, 348, 344, 344, 342}, 
			 7);
 
		 /* *********************************************
			* p85_reflectionsLeft.csv
			* *********************************************/
 
		 gc.setColor(new Color(255, 129, 0, 255));
		 gc.fillPolygon(
			 new int[] {344, 350, 352, 347}, 
			 new int[] {249, 249, 251, 252}, 
			 4);
		 gc.setColor(new Color(255, 129, 0, 255));
		 gc.fillPolygon(
			 new int[] {347, 344, 350, 351}, 
			 new int[] {252, 254, 254, 252}, 
			 4);
		 gc.setColor(new Color(255, 92, 12, 255));
		 gc.fillPolygon(
			 new int[] {345, 357, 357, 352, 346, 349, 347, 346, 344, 345}, 
			 new int[] {259, 259, 260, 260, 263, 265, 269, 269, 264, 261}, 
			 10);
		 gc.setColor(new Color(221, 142, 21, 255));
		 gc.fillPolygon(
			 new int[] {372, 362, 360, 366, 371}, 
			 new int[] {258, 258, 259, 260, 258}, 
			 5);
		 gc.setColor(new Color(255, 148, 0, 255));
		 gc.fillPolygon(
			 new int[] {363, 360, 364, 367, 372, 370, 366}, 
			 new int[] {263, 265, 266, 265, 265, 263, 264}, 
			 7);
		 gc.setColor(new Color(255, 121, 17, 255));
		 gc.fillPolygon(
			 new int[] {346, 344, 346, 346, 344, 344, 344, 343, 343, 348, 348, 348, 348, 348, 347}, 
			 new int[] {270, 273, 275, 276, 276, 280, 281, 284, 288, 286, 280, 278, 276, 274, 270}, 
			 15);
		 gc.setColor(new Color(236, 128, 40, 255));
		 gc.fillPolygon(
			 new int[] {347, 353, 358, 361, 360, 354, 348, 345}, 
			 new int[] {272, 271, 270, 271, 273, 272, 273, 273}, 
			 8);
		 gc.setColor(new Color(236, 133, 58, 255));
		 gc.fillPolygon(
			 new int[] {348, 353, 356, 358, 354, 347}, 
			 new int[] {276, 275, 275, 276, 278, 276}, 
			 6);
		 gc.setColor(new Color(232, 132, 54, 255));
		 gc.fillPolygon(
			 new int[] {342, 336, 332, 341}, 
			 new int[] {276, 275, 278, 278}, 
			 4);
		 gc.setColor(new Color(250, 134, 0, 255));
		 gc.fillPolygon(
			 new int[] {364, 367, 375, 370, 367}, 
			 new int[] {271, 270, 270, 271, 272}, 
			 5);
		 gc.setColor(new Color(255, 150, 30, 255));
		 gc.fillPolygon(
			 new int[] {359, 371, 382, 372, 364}, 
			 new int[] {277, 274, 274, 275, 277}, 
			 5);
		 gc.setColor(new Color(220, 139, 0, 255));
		 gc.fillPolygon(
			 new int[] {363, 366, 373, 379, 370}, 
			 new int[] {283, 280, 281, 281, 283}, 
			 5);
		 gc.setColor(new Color(215, 152, 39, 255));
		 gc.fillPolygon(
			 new int[] {349, 344, 343, 346, 344, 345, 343, 346, 352, 357, 351, 356, 356, 359, 362, 369, 377, 379, 375, 370, 370, 363, 363, 361, 359, 354}, 
			 new int[] {286, 287, 288, 293, 295, 301, 309, 313, 315, 312, 304, 300, 293, 298, 299, 298, 298, 295, 293, 292, 286, 285, 288, 290, 285, 285}, 
			 26);
		 gc.setColor(new Color(255, 142, 48, 255));
		 gc.fillPolygon(
			 new int[] {358, 356, 365, 372, 376, 373, 366, 368, 362}, 
			 new int[] {285, 295, 299, 299, 296, 292, 291, 284, 285}, 
			 9);
		 gc.setColor(new Color(221, 139, 11, 255));
		 gc.fillPolygon(
			 new int[] {362, 361, 364, 371, 372, 367}, 
			 new int[] {300, 306, 307, 305, 304, 301}, 
			 6);
		 gc.setColor(new Color(241, 131, 44, 255));
		 gc.fillPolygon(
			 new int[] {374, 367, 363, 359, 362, 369, 374, 377, 375}, 
			 new int[] {307, 309, 309, 311, 312, 312, 313, 312, 308}, 
			 9);
		 gc.setColor(new Color(202, 106, 6, 255));
		 gc.fillPolygon(
			 new int[] {376, 356, 359, 367, 374, 377}, 
			 new int[] {313, 314, 318, 316, 318, 318}, 
			 6);
		 gc.setColor(new Color(255, 105, 0, 255));
		 gc.fillPolygon(
			 new int[] {358, 360, 365, 363, 363, 359, 363, 363, 365, 365, 366, 367, 369, 369, 370, 373, 375, 377, 377, 373, 367}, 
			 new int[] {318, 323, 325, 329, 330, 332, 334, 336, 337, 335, 332, 332, 332, 328, 327, 323, 322, 320, 318, 319, 318}, 
			 21);
		 gc.setColor(new Color(223, 153, 58, 255));
		 gc.fillPolygon(
			 new int[] {387, 384, 381, 383, 393, 398, 402, 402, 406, 405, 400, 390}, 
			 new int[] {287, 288, 292, 294, 294, 294, 294, 294, 292, 289, 288, 289}, 
			 12);
		 gc.setColor(new Color(225, 154, 46, 255));
		 gc.fillPolygon(
			 new int[] {392, 391, 391, 387, 395, 400, 404, 402, 392}, 
			 new int[] {299, 303, 303, 305, 305, 307, 301, 297, 299}, 
			 9);
		 gc.setColor(new Color(237, 169, 26, 255));
		 gc.fillPolygon(
			 new int[] {394, 386, 395, 407, 403}, 
			 new int[] {310, 312, 312, 312, 310}, 
			 5);
		 gc.setColor(new Color(234, 141, 20, 255));
		 gc.fillPolygon(
			 new int[] {381, 392, 394, 387, 384, 382, 390, 396, 407, 406, 406, 394}, 
			 new int[] {315, 317, 318, 320, 320, 322, 322, 324, 325, 319, 314, 314}, 
			 12);
		 gc.setColor(new Color(213, 137, 15, 255));
		 gc.fillPolygon(
			 new int[] {392, 378, 368, 382, 387, 397, 405, 407, 408, 404}, 
			 new int[] {325, 326, 332, 331, 333, 333, 335, 330, 327, 323}, 
			 10);
		 gc.setColor(new Color(221, 147, 22, 255));
		 gc.fillPolygon(
			 new int[] {394, 397, 389, 382, 380, 388, 395, 400, 406, 400, 400}, 
			 new int[] {332, 335, 339, 341, 343, 345, 342, 343, 342, 339, 335}, 
			 11);
		 gc.setColor(new Color(240, 143, 46, 255));
		 gc.fillPolygon(
			 new int[] {394, 388, 384, 391, 392, 382, 380, 383, 373, 373, 386, 390, 392, 386, 387, 394, 403, 407, 405, 401, 412, 418, 415, 407, 406, 405, 394}, 
			 new int[] {344, 345, 350, 352, 357, 348, 349, 354, 354, 356, 357, 359, 361, 361, 363, 362, 363, 361, 358, 355, 355, 353, 352, 351, 346, 345, 346}, 
			 27);
		 gc.setColor(new Color(200, 120, 33, 255));
		 gc.fillPolygon(
			 new int[] {386, 382, 383, 394, 395}, 
			 new int[] {364, 366, 368, 368, 364}, 
			 5);
		 gc.setColor(new Color(252, 171, 17, 255));
		 gc.fillPolygon(
			 new int[] {389, 383, 389, 393}, 
			 new int[] {369, 370, 374, 370}, 
			 4);
		 gc.setColor(new Color(200, 104, 27, 255));
		 gc.fillPolygon(
			 new int[] {395, 391, 394, 400, 407, 395}, 
			 new int[] {373, 376, 382, 380, 375, 375}, 
			 6);
		 gc.setColor(new Color(228, 150, 50, 255));
		 gc.fillPolygon(
			 new int[] {421, 432, 444, 448, 450, 451, 447, 441, 435, 432, 429, 423, 423, 421, 422, 422}, 
			 new int[] {311, 311, 311, 311, 317, 326, 324, 324, 325, 327, 327, 326, 321, 318, 315, 312}, 
			 16);
		 gc.setColor(new Color(222, 138, 16, 255));
		 gc.fillPolygon(
			 new int[] {450, 441, 437, 432, 425, 423, 422, 427, 427, 422, 431, 432, 436, 436, 443, 448, 451, 453, 452, 452, 450, 452, 453, 451, 450, 444}, 
			 new int[] {336, 336, 336, 338, 339, 340, 344, 346, 347, 349, 350, 354, 353, 357, 352, 353, 353, 352, 350, 346, 345, 343, 341, 337, 335, 336}, 
			 26);
		 gc.setColor(new Color(235, 122, 30, 255));
		 gc.fillPolygon(
			 new int[] {449, 444, 440, 436, 431, 423, 425, 433, 441, 447, 448, 428, 421, 422, 429, 433, 428, 428, 429, 430, 430, 422, 421, 422, 426, 430, 435, 432, 439, 447, 450, 456, 462, 452, 452, 450, 455, 467, 455, 458, 467, 461, 453, 450, 449, 440, 430}, 
			 new int[] {359, 359, 361, 363, 364, 368, 368, 366, 367, 367, 370, 372, 371, 373, 374, 375, 377, 379, 383, 387, 391, 390, 391, 396, 398, 393, 388, 395, 396, 397, 391, 388, 384, 385, 379, 377, 373, 373, 373, 372, 368, 367, 365, 362, 360, 361, 363}, 
			 47);
		 gc.setColor(new Color(234, 99, 0, 255));
		 gc.fillPolygon(
			 new int[] {424, 426, 424, 425, 431, 431, 432, 433}, 
			 new int[] {328, 332, 336, 339, 338, 334, 330, 325}, 
			 8);
		 gc.setColor(new Color(172, 69, 0, 255));
		 gc.fillPolygon(
			 new int[] {427, 423, 424, 430, 433, 429}, 
			 new int[] {304, 308, 312, 313, 311, 306}, 
			 6);
		 gc.setColor(new Color(173, 142, 78, 255));
		 gc.fillPolygon(
			 new int[] {449, 440, 437, 432, 429, 424, 423, 428, 437, 442, 445, 450, 457, 458, 455}, 
			 new int[] {296, 297, 298, 299, 298, 300, 303, 303, 304, 303, 305, 305, 304, 300, 296}, 
			 15);
		 gc.setColor(new Color(217, 186, 34, 255));
		 gc.fillPolygon(
			 new int[] {452, 449, 446, 450, 454, 455}, 
			 new int[] {305, 305, 309, 310, 310, 306}, 
			 6);
		 gc.setColor(new Color(129, 120, 41, 255));
		 gc.fillPolygon(
			 new int[] {450, 446, 450, 448, 452, 452, 450, 451, 450, 453, 454, 459, 455, 457, 456, 456, 458, 453}, 
			 new int[] {310, 311, 313, 317, 318, 321, 323, 326, 329, 330, 334, 332, 329, 326, 321, 316, 311, 311}, 
			 18);
		 gc.setColor(new Color(217, 136, 19, 255));
		 gc.fillPolygon(
			 new int[] {457, 453, 455, 457, 462, 459}, 
			 new int[] {322, 327, 328, 331, 331, 325}, 
			 6);
		 gc.setColor(new Color(175, 154, 87, 255));
		 gc.fillPolygon(
			 new int[] {460, 453, 451, 452, 450, 455, 460, 463, 460}, 
			 new int[] {337, 336, 340, 342, 345, 345, 342, 340, 337}, 
			 9);
		 gc.setColor(new Color(149, 153, 103, 255));
		 gc.fillPolygon(
			 new int[] {456, 451, 450, 450, 458, 460, 459}, 
			 new int[] {344, 346, 348, 351, 350, 346, 345}, 
			 7);
		 gc.setColor(new Color(169, 167, 92, 255));
		 gc.fillPolygon(
			 new int[] {473, 465, 449, 438, 434, 429, 437, 453, 465, 474, 479, 478, 469}, 
			 new int[] {285, 286, 286, 286, 289, 291, 293, 294, 293, 293, 290, 286, 286}, 
			 13);
		 gc.setColor(new Color(243, 246, 139, 255));
		 gc.fillPolygon(
			 new int[] {471, 467, 466, 466, 473, 471}, 
			 new int[] {276, 277, 277, 283, 284, 276}, 
			 6);
		 gc.setColor(new Color(249, 229, 82, 255));
		 gc.fillPolygon(
			 new int[] {469, 468, 469, 473, 472}, 
			 new int[] {267, 269, 272, 272, 268}, 
			 5);
		 gc.setColor(new Color(117, 123, 35, 255));
		 gc.fillPolygon(
			 new int[] {445, 447, 453, 460, 460, 457, 455, 459, 455, 450, 452, 450, 449}, 
			 new int[] {269, 281, 281, 280, 277, 274, 274, 273, 270, 269, 278, 277, 269}, 
			 13);
		 gc.setColor(new Color(86, 89, 18, 255));
		 gc.fillPolygon(
			 new int[] {447, 449, 459, 464, 458, 449}, 
			 new int[] {259, 263, 260, 258, 257, 258}, 
			 6);
		 gc.setColor(new Color(147, 146, 100, 255));
		 gc.fillPolygon(
			 new int[] {470, 469, 470, 470, 469, 468, 466, 477, 475, 476, 479, 481, 473, 475, 475}, 
			 new int[] {298, 302, 305, 307, 313, 315, 319, 317, 313, 308, 305, 304, 302, 298, 294}, 
			 15);
		 gc.setColor(new Color(106, 78, 38, 255));
		 gc.fillPolygon(
			 new int[] {477, 471, 474, 481, 478}, 
			 new int[] {326, 328, 329, 328, 324}, 
			 5);
		 gc.setColor(new Color(103, 99, 54, 255));
		 gc.fillPolygon(
			 new int[] {469, 466, 462, 469, 476, 472}, 
			 new int[] {326, 324, 328, 329, 330, 326}, 
			 6);
		 gc.setColor(new Color(255, 255, 246, 255));
		 gc.fillPolygon(
			 new int[] {483, 483, 482, 476, 476, 476, 480, 480, 484, 482, 485, 483}, 
			 new int[] {332, 336, 337, 339, 341, 343, 345, 347, 347, 340, 337, 329}, 
			 12);
		 gc.setColor(new Color(118, 132, 44, 255));
		 gc.fillPolygon(
			 new int[] {473, 468, 464, 465, 459, 471, 478, 471}, 
			 new int[] {341, 340, 338, 342, 344, 344, 343, 341}, 
			 8);
		 gc.setColor(new Color(255, 255, 128, 255));
		 gc.fillPolygon(
			 new int[] {414, 412, 412, 414, 417, 414}, 
			 new int[] {273, 276, 279, 279, 277, 275}, 
			 6);
		 gc.setColor(new Color(254, 250, 99, 255));
		 gc.fillPolygon(
			 new int[] {415, 412, 413, 416}, 
			 new int[] {281, 281, 283, 282}, 
			 4);
		 gc.setColor(new Color(220, 234, 37, 255));
		 gc.fillPolygon(
			 new int[] {406, 405, 403, 409, 407}, 
			 new int[] {276, 274, 279, 281, 278}, 
			 5);
		 gc.setColor(new Color(199, 178, 99, 255));
		 gc.fillPolygon(
			 new int[] {405, 399, 390, 400, 406}, 
			 new int[] {272, 272, 272, 273, 275}, 
			 5);
		 gc.setColor(new Color(198, 170, 63, 255));
		 gc.fillPolygon(
			 new int[] {400, 389, 399, 404}, 
			 new int[] {269, 269, 270, 268}, 
			 4);
		 gc.setColor(new Color(215, 212, 115, 255));
		 gc.fillPolygon(
			 new int[] {510, 501, 504, 511, 515}, 
			 new int[] {326, 326, 330, 329, 327}, 
			 5);
 
		 /* *********************************************
			* p86_reflectionsRight.csv
			* *********************************************/
 
		 gc.setColor(new Color(15, 33, 45, 255));
		 gc.fillPolygon(
			 new int[] {351, 352, 355, 352, 354, 360, 362, 364, 369, 375, 377, 381, 384, 384, 385, 394, 396, 398, 400, 403, 404, 417, 431, 437, 437, 435, 433, 436, 444, 455, 464, 474, 485, 490, 498, 505, 507, 518, 530, 543, 559, 575, 581, 578, 561, 543, 497, 471, 451, 441, 427, 409, 385, 378}, 
			 new int[] {229, 233, 238, 243, 252, 254, 251, 253, 257, 253, 249, 251, 259, 265, 272, 281, 278, 268, 259, 260, 272, 286, 292, 292, 282, 272, 267, 260, 257, 258, 262, 273, 282, 277, 274, 278, 283, 277, 273, 273, 277, 277, 261, 249, 237, 237, 235, 235, 230, 228, 228, 233, 232, 233}, 
			 54);
 
		 /* *********************************************
			* p87_streetColorsRight.csv
			* *********************************************/
 
		 gc.setColor(new Color(0, 0, 0, 255));
		 gc.fillPolygon(
			 new int[] {260, 261, 258, 251, 248, 253, 254, 254, 251, 250, 252, 252, 254, 254, 255, 257, 257, 259, 258, 257, 256, 256, 259}, 
			 new int[] {219, 217, 215, 216, 218, 219, 218, 223, 223, 228, 231, 236, 239, 241, 242, 239, 235, 234, 224, 222, 221, 218, 218}, 
			 23);
		 gc.setColor(new Color(10, 80, 88, 255));
		 gc.fillPolygon(
			 new int[] {268, 269, 265, 266, 266, 268, 269, 270, 271, 272, 274, 274, 275, 276, 277, 278, 279, 276, 273, 270, 271}, 
			 new int[] {221, 224, 225, 238, 239, 241, 238, 241, 240, 238, 239, 242, 238, 242, 237, 238, 231, 229, 229, 227, 224}, 
			 21);
		 gc.setColor(new Color(10, 60, 70, 255));
		 gc.fillPolygon(
			 new int[] {272, 274, 277, 278, 281, 281, 283, 284, 285, 286, 284, 282, 281, 282, 281, 277, 274, 272, 270}, 
			 new int[] {218, 217, 217, 217, 221, 223, 222, 223, 221, 224, 227, 226, 229, 231, 233, 233, 227, 224, 222}, 
			 19);
		 gc.setColor(new Color(9, 57, 80, 255));
		 gc.fillPolygon(
			 new int[] {288, 289, 295, 296, 296, 298, 299, 302, 300, 300, 300, 297, 297, 295, 292, 293, 290, 293, 293, 288}, 
			 new int[] {216, 214, 215, 216, 219, 220, 224, 226, 228, 236, 239, 240, 241, 241, 239, 231, 226, 222, 216, 218}, 
			 20);
		 gc.setColor(new Color(9, 57, 80, 255));
		 gc.fillPolygon(
			 new int[] {300, 303, 310, 306, 307, 309, 310, 308, 307, 306, 304, 303, 302, 302, 305, 305}, 
			 new int[] {213, 212, 214, 215, 218, 218, 221, 228, 228, 238, 237, 228, 226, 221, 217, 215}, 
			 16);
 
		 /* *********************************************
			* p90_frontMiddlePeople.csv
			* *********************************************/
 
		 gc.setColor(new Color(4, 33, 41, 255));
		 gc.fillPolygon(
			 new int[] {307, 316, 325, 325, 318, 314, 314, 318, 319, 320, 320, 318, 318, 320, 321, 323, 323, 324, 321, 326, 324, 326, 325, 328, 330, 330, 333, 332, 332, 333, 334, 339, 337, 337, 335, 335, 337, 337, 340, 342, 340, 338, 334, 331, 331, 345, 345, 339, 331, 321, 312, 308}, 
			 new int[] {208, 209, 210, 214, 220, 228, 231, 234, 242, 242, 246, 246, 262, 263, 267, 266, 267, 272, 276, 276, 276, 275, 268, 265, 266, 276, 277, 275, 270, 266, 263, 262, 251, 237, 235, 232, 232, 234, 234, 233, 229, 224, 217, 215, 211, 216, 213, 207, 204, 204, 205, 206}, 
			 52);
		 gc.setColor(new Color(14, 24, 25, 255));
		 gc.fillPolygon(
			 new int[] {222, 240, 240, 237, 234, 235, 234, 234, 235, 237, 239, 236, 236, 236, 239, 240, 248, 248, 250, 249, 251, 251, 250, 250, 249, 251, 251, 249, 247, 246, 253, 261, 262, 255, 246, 237, 232, 228, 225}, 
			 new int[] {207, 203, 207, 209, 215, 225, 228, 231, 232, 232, 234, 234, 249, 255, 254, 261, 262, 258, 256, 253, 250, 245, 236, 229, 225, 227, 217, 209, 204, 202, 200, 200, 198, 194, 194, 194, 196, 199, 203}, 
			 39);
 
		 /* *********************************************
			* p91_frontPeople.csv
			* *********************************************/

			gc.setColor(new Color(4, 33, 41, 255));
			gc.fillPolygon(
				new int[] {307, 316, 325, 325, 318, 314, 314, 318, 319, 320, 320, 318, 318, 320, 321, 323, 323, 324, 321, 326, 324, 326, 325, 328, 330, 330, 333, 332, 332, 333, 334, 339, 337, 337, 335, 335, 337, 337, 340, 342, 340, 338, 334, 331, 331, 345, 345, 339, 331, 321, 312, 308}, 
				new int[] {208, 209, 210, 214, 220, 228, 231, 234, 242, 242, 246, 246, 262, 263, 267, 266, 267, 272, 276, 276, 276, 275, 268, 265, 266, 276, 277, 275, 270, 266, 263, 262, 251, 237, 235, 232, 232, 234, 234, 233, 229, 224, 217, 215, 211, 216, 213, 207, 204, 204, 205, 206}, 
				52);

			gc.setColor(new Color(14, 24, 25, 255));
			gc.fillPolygon(
				new int[] {222, 240, 240, 237, 234, 235, 234, 234, 235, 237, 239, 236, 236, 236, 239, 240, 248, 248, 250, 249, 251, 251, 250, 250, 249, 251, 251, 249, 247, 246, 253, 261, 262, 255, 246, 237, 232, 228, 225}, 
				new int[] {207, 203, 207, 209, 215, 225, 228, 231, 232, 232, 234, 234, 249, 255, 254, 261, 262, 258, 256, 253, 250, 245, 236, 229, 225, 227, 217, 209, 204, 202, 200, 200, 198, 194, 194, 194, 196, 199, 203}, 
				39);
	}
}
