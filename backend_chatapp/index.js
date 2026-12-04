const { GoogleGenerativeAI } = require("@google/generative-ai");
const express = require('express');
const cors = require('cors');
require('dotenv').config();

const app = express();
const port = process.env.PORT || 3000;

// const { createFile } = require('./utils/createFile')
// const { deleteFile } = require('./utils/deleteFile')
const geminiApiKey = process.env.GEMINI_API_KEY;
if (!geminiApiKey) {
    throw new Error('GEMINI_API_KEY must be configured');
}
const gemini = new GoogleGenerativeAI(process.env.GEMINI_API_KEY);

const geminiConfig = {
    temperature: 0.9,
    topP: 1,
    topK: 1,
    maxOutputTokens: 4096,
};

const geminiModel = gemini.getGenerativeModel({
    model: "gemini-pro", // or "gemini-1.5-flash" if available for you.
    geminiConfig,
});

app.use(cors()); // Enable CORS for all origins (or configure as needed)
app.use(express.json());

app.post('/botresponse', async (req, res) => {
    console.log("hi")
    try {

        const { prompt } = req.body; // Get the prompt from the request body
        if (!prompt) {
            return res.status(400).json({ error: 'Prompt is required' });
        }

        const result = await geminiModel.generateContent(
            {
                "contents": [{
                    "parts": [{ "text": prompt }]
                }]
            }
        );

        const generatedText = result?.response?.candidates?.[0]?.content?.parts?.map(part => part.text)?.join('') || "No response from Gemini.";



        res.json(({ "message": generatedText })); // Send the generated text back to the client

    } catch (error) {
        console.error('Error generating text:', error);
        res.status(500).json({ error: 'Error generating text' });
    }
});

app.post('/submit', async (req, res) => {
    console.log(req.body);
    // const inDate = new Date()
    // const { language, code, input } = req.body
    // if (!language) return res.json({ error: 'No language mentioned' })
    // if (!code) return res.json({ error: 'Empty code' })
    // const fileCreatedPath = await createFile(code, language)
    // const inputFile = await createFile(input, 'txt')
    // if (language === 'cpp') {
    //     const out = await runcpp(fileCreatedPath, inputFile)
    //     out.push(new Date() - inDate);
    //     deleteFile(fileCreatedPath)
    //     deleteFile(inputFile)
    //     res.send(out);
    // }
    // if (language === 'java') {
    //     const out = await runjava(fileCreatedPath, inputFile)
    //     out.push(new Date() - inDate);
    //     deleteFile(fileCreatedPath)
    //     deleteFile(inputFile)
    //     res.send(out);
    // }
    // if (language === 'py') {
    //     const out = await runpy(fileCreatedPath, inputFile)
    //     out.push(new Date() - inDate);
    //     deleteFile(fileCreatedPath)
    //     deleteFile(inputFile)
    //     res.send(out);
    // }
    // if (language === 'c') {
    //     const out = await runc(fileCreatedPath, inputFile)
    //     out.push(new Date() - inDate);
    //     deleteFile(fileCreatedPath)
    //     deleteFile(inputFile)
    //     res.send(out);
    // }

    res.send("request send")
})

app.get('/api/greeting', (req, res) => {
    console.log("backend connected")

    res.json({ "message": 'Hello from Node.js backend!' });

});

app.listen(port, () => {
    console.log(`Server listening on port ${port}`);
});